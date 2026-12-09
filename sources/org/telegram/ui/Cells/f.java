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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class f extends hf9 implements zu7 {
    public static final byte[] r3 = new byte[1024];
    public boolean g3;
    public final xs h3;
    public final HashMap i3;
    public final HashMap j3;
    public mwb k3;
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
            lxb.h(nwb.h5, null, this);
        } else {
            lxb.h(nwb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        xs xsVar = new xs((byte) 18);
        this.h3 = xsVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        xsVar.i1(0);
        setLayoutManager(xsVar);
        e eVar2 = new e(this, context);
        this.l3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new ve9() { // from class: org.telegram.ui.Cells.a
            @Override // ve9
            public final void d(int i2, View view) {
                mwb mwbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.I1(mwbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.A0(left - bm.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.A0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new xe9() { // from class: org.telegram.ui.Cells.b
            @Override // xe9
            public final boolean d(int i2, View view) {
                f.this.J1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void G1(mwb mwbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == mwbVar && themesHorizontalListCell$InnerThemeView.c()) {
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
            mwb C0 = this.o3 == 1 ? nwb.J : nwb.C0();
            this.k3 = C0;
            ArrayList arrayList = this.n3;
            int indexOf = arrayList.indexOf(C0);
            if (indexOf >= 0 || (indexOf = this.m3.indexOf(this.k3) + arrayList.size()) >= 0) {
                this.h3.g1(indexOf, (i - bm.M(76.0f)) / 2);
            }
        }
    }

    public final void I1(mwb mwbVar, View view) {
        TLRPC.TL_theme tL_theme = mwbVar.G;
        if (tL_theme != null) {
            if (!mwbVar.V) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.q3;
                if (eVar != null) {
                    eVar.presentFragment(new mzb(mwbVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.o3 == 1 || mwbVar.o()) ? "lastDarkTheme" : "lastDayTheme", mwbVar.k());
        edit.commit();
        if (this.o3 == 1) {
            if (mwbVar == nwb.J) {
                return;
            }
            boolean z = nwb.I == nwb.J;
            nwb.J = mwbVar;
            if (z) {
                nwb.l(true);
            }
        } else if (mwbVar == nwb.C0()) {
            return;
        } else {
            nwb.K1(mwbVar, false, -1, view);
        }
        K1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.b0.o3 == 1 ? nwb.J : nwb.C0()), true);
            }
        }
        r14.q(mwbVar, mwbVar.Z);
        if (this.o3 != 1) {
            nwb.M1(this.q3);
        }
    }

    public abstract void K1();

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != dv7.a2) {
            if (i == dv7.b2) {
                this.i3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        byte b = 1;
        File file = (File) objArr[1];
        mwb mwbVar = (mwb) this.i3.get(str);
        if (mwbVar != null) {
            this.i3.remove(str);
            if (this.j3.remove(mwbVar) != null) {
                Utilities.e.b(new izb(this, mwbVar, file, b));
            } else {
                G1(mwbVar);
            }
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            dv7.f(i).b(this, dv7.a2);
            dv7.f(i).b(this, dv7.b2);
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            dv7.f(i).n(this, dv7.a2);
            dv7.f(i).n(this, dv7.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.g3) {
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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

    public void J1(mwb mwbVar) {
    }
}
