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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class f extends ce9 implements ut7 {
    public static final byte[] r3 = new byte[1024];
    public boolean g3;
    public final rs h3;
    public final HashMap i3;
    public final HashMap j3;
    public rvb k3;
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
            qwb.h(svb.h5, null, this);
        } else {
            qwb.h(svb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        rs rsVar = new rs((byte) 18);
        this.h3 = rsVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        rsVar.i1(0);
        setLayoutManager(rsVar);
        e eVar2 = new e(this, context);
        this.l3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new qd9() { // from class: org.telegram.ui.Cells.a
            @Override // qd9
            public final void d(int i2, View view) {
                rvb rvbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.I1(rvbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.A0(left - ul.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.A0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new sd9() { // from class: org.telegram.ui.Cells.b
            @Override // sd9
            public final boolean d(int i2, View view) {
                f.this.J1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void G1(rvb rvbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == rvbVar && themesHorizontalListCell$InnerThemeView.c()) {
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
            rvb C0 = this.o3 == 1 ? svb.J : svb.C0();
            this.k3 = C0;
            ArrayList arrayList = this.n3;
            int indexOf = arrayList.indexOf(C0);
            if (indexOf >= 0 || (indexOf = this.m3.indexOf(this.k3) + arrayList.size()) >= 0) {
                this.h3.g1(indexOf, (i - ul.M(76.0f)) / 2);
            }
        }
    }

    public final void I1(rvb rvbVar, View view) {
        TLRPC.TL_theme tL_theme = rvbVar.G;
        if (tL_theme != null) {
            if (!rvbVar.V) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.q3;
                if (eVar != null) {
                    eVar.presentFragment(new syb(rvbVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.o3 == 1 || rvbVar.o()) ? "lastDarkTheme" : "lastDayTheme", rvbVar.k());
        edit.commit();
        if (this.o3 == 1) {
            if (rvbVar == svb.J) {
                return;
            }
            boolean z = svb.I == svb.J;
            svb.J = rvbVar;
            if (z) {
                svb.l(true);
            }
        } else if (rvbVar == svb.C0()) {
            return;
        } else {
            svb.K1(rvbVar, false, -1, view);
        }
        K1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.b0.o3 == 1 ? svb.J : svb.C0()), true);
            }
        }
        m14.q(rvbVar, rvbVar.Z);
        if (this.o3 != 1) {
            svb.M1(this.q3);
        }
    }

    public abstract void K1();

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yt7.a2) {
            if (i == yt7.b2) {
                this.i3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        byte b = 1;
        File file = (File) objArr[1];
        rvb rvbVar = (rvb) this.i3.get(str);
        if (rvbVar != null) {
            this.i3.remove(str);
            if (this.j3.remove(rvbVar) != null) {
                Utilities.e.b(new oyb(this, rvbVar, file, b));
            } else {
                G1(rvbVar);
            }
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            yt7.f(i).b(this, yt7.a2);
            yt7.f(i).b(this, yt7.b2);
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            yt7.f(i).n(this, yt7.a2);
            yt7.f(i).n(this, yt7.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.g3) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(20.0f) : 0), getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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

    public void J1(rvb rvbVar) {
    }
}
