package org.telegram.ui.Cells;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class f extends ag9 implements kv7 {
    public static final byte[] r3 = new byte[1024];
    public boolean g3;
    public final ys h3;
    public final HashMap i3;
    public final HashMap j3;
    public uxb k3;
    public final e l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final byte o3;
    public int p3;
    public final org.telegram.ui.ActionBar.e q3;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.i3 = new HashMap();
        this.j3 = new HashMap();
        this.m3 = arrayList2;
        this.n3 = arrayList;
        this.o3 = i;
        this.q3 = eVar;
        if (i == 2) {
            xyb.h(vxb.b5, null, this);
        } else {
            xyb.h(vxb.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        ys ysVar = new ys((byte) 18);
        this.h3 = ysVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        ysVar.i1(0);
        setLayoutManager(ysVar);
        e eVar2 = new e(this, context);
        this.l3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new of9() { // from class: org.telegram.ui.Cells.a
            @Override // of9
            public final void c(int i2, View view) {
                uxb uxbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.I1(uxbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.B0(left - bm.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.B0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new qf9() { // from class: org.telegram.ui.Cells.b
            @Override // qf9
            public final boolean c(int i2, View view) {
                f.this.J1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void G1(uxb uxbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == uxbVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void H1(int i) {
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            uxb A0 = this.o3 == 1 ? vxb.J : vxb.A0();
            this.k3 = A0;
            ArrayList arrayList = this.n3;
            int indexOf = arrayList.indexOf(A0);
            if (indexOf >= 0 || (indexOf = this.m3.indexOf(this.k3) + arrayList.size()) >= 0) {
                this.h3.g1(indexOf, (i - bm.M(76.0f)) / 2);
            }
        }
    }

    public final void I1(uxb uxbVar, View view) {
        TLRPC.TL_theme tL_theme = uxbVar.G;
        if (tL_theme != null) {
            if (!uxbVar.V) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.q3;
                if (eVar != null) {
                    eVar.presentFragment(new y0c(uxbVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.o3 == 1 || uxbVar.o()) ? "lastDarkTheme" : "lastDayTheme", uxbVar.k());
        edit.commit();
        if (this.o3 == 1) {
            if (uxbVar == vxb.J) {
                return;
            }
            boolean z = vxb.I == vxb.J;
            vxb.J = uxbVar;
            if (z) {
                vxb.l(true);
            }
        } else if (uxbVar == vxb.A0()) {
            return;
        } else {
            vxb.J1(uxbVar, false, -1, view);
        }
        K1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.b0.o3 == 1 ? vxb.J : vxb.A0()), true);
            }
        }
        c24.q(uxbVar, uxbVar.Z);
        if (this.o3 != 1) {
            vxb.L1(this.q3);
        }
    }

    public abstract void K1();

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.a2) {
            if (i == ov7.b2) {
                this.i3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        uxb uxbVar = (uxb) this.i3.get(str);
        if (uxbVar != null) {
            this.i3.remove(str);
            if (this.j3.remove(uxbVar) != null) {
                Utilities.e.b(new ytb(this, uxbVar, file, (byte) 4));
            } else {
                G1(uxbVar);
            }
        }
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            ov7.f(i).b(this, ov7.a2);
            ov7.f(i).b(this, ov7.b2);
        }
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            ov7.f(i).n(this, ov7.a2);
            ov7.f(i).n(this, ov7.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.g3) {
            canvas.drawLine(fi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, vxb.h0);
        }
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        m1();
    }

    public void setDrawDivider(boolean z) {
        this.g3 = z;
    }

    public void J1(uxb uxbVar) {
    }
}
