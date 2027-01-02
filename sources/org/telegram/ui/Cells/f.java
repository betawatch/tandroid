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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class f extends a89 implements fq7 {
    public static final byte[] t3 = new byte[1024];
    public boolean i3;
    public final nt j3;
    public final HashMap k3;
    public final HashMap l3;
    public dve m3;
    public final e n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public final byte q3;
    public int r3;
    public final org.telegram.ui.ActionBar.e s3;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.k3 = new HashMap();
        this.l3 = new HashMap();
        this.o3 = arrayList2;
        this.p3 = arrayList;
        this.q3 = i;
        this.s3 = eVar;
        if (i == 2) {
            fwe.h(eve.b5, null, this);
        } else {
            fwe.h(eve.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        nt ntVar = new nt((byte) 18);
        this.j3 = ntVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        ntVar.i1(0);
        setLayoutManager(ntVar);
        e eVar2 = new e(this, context);
        this.n3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new o79() { // from class: org.telegram.ui.Cells.a
            @Override // o79
            public final void f(int i2, View view) {
                dve dveVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.K1(dveVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - pm.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new q79() { // from class: org.telegram.ui.Cells.b
            @Override // q79
            public final boolean f(int i2, View view) {
                f.this.L1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void I1(dve dveVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == dveVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.Y = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void J1(int i) {
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            dve B0 = this.q3 == 1 ? eve.J : eve.B0();
            this.m3 = B0;
            ArrayList arrayList = this.p3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf >= 0 || (indexOf = this.o3.indexOf(this.m3) + arrayList.size()) >= 0) {
                this.j3.g1(indexOf, (i - pm.M(76.0f)) / 2);
            }
        }
    }

    public final void K1(dve dveVar, View view) {
        i1d i1dVar = dveVar.J;
        if (i1dVar != null) {
            if (!dveVar.Y) {
                return;
            }
            if (i1dVar.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.s3;
                if (eVar != null) {
                    eVar.presentFragment(new yxe(dveVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.q3 == 1 || dveVar.o()) ? "lastDarkTheme" : "lastDayTheme", dveVar.k());
        edit.commit();
        if (this.q3 == 1) {
            if (dveVar == eve.J) {
                return;
            }
            boolean z = eve.I == eve.J;
            eve.J = dveVar;
            if (z) {
                eve.l(true);
            }
        } else if (dveVar == eve.B0()) {
            return;
        } else {
            eve.K1(dveVar, false, -1, view);
        }
        M1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.e0.q3 == 1 ? eve.J : eve.B0()), true);
            }
        }
        oz3.r(dveVar, dveVar.c0);
        if (this.q3 != 1) {
            eve.M1(this.s3);
        }
    }

    public abstract void M1();

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.a2) {
            if (i == jq7.b2) {
                this.k3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        dve dveVar = (dve) this.k3.get(str);
        if (dveVar != null) {
            this.k3.remove(str);
            if (this.l3.remove(dveVar) != null) {
                Utilities.e.b(new r2b((Object) this, (Object) dveVar, (Object) file, (byte) 15));
            } else {
                I1(dveVar);
            }
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            jq7.f(i).b(this, jq7.a2);
            jq7.f(i).b(this, jq7.b2);
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            jq7.f(i).n(this, jq7.a2);
            jq7.f(i).n(this, jq7.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.i3) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        n1();
    }

    public void setDrawDivider(boolean z) {
        this.i3 = z;
    }

    public void L1(dve dveVar) {
    }
}
