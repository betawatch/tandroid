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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class f extends ch9 implements ax7 {
    public static final byte[] t3 = new byte[1024];
    public boolean i3;
    public final lt j3;
    public final HashMap k3;
    public final HashMap l3;
    public xle m3;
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
            ane.h(yle.b5, null, this);
        } else {
            ane.h(yle.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        lt ltVar = new lt((byte) 18);
        this.j3 = ltVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        ltVar.i1(0);
        setLayoutManager(ltVar);
        e eVar2 = new e(this, context);
        this.n3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new qg9() { // from class: org.telegram.ui.Cells.a
            @Override // qg9
            public final void f(int i2, View view) {
                xle xleVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.K1(xleVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - nm.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new sg9() { // from class: org.telegram.ui.Cells.b
            @Override // sg9
            public final boolean f(int i2, View view) {
                f.this.L1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void I1(xle xleVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == xleVar && themesHorizontalListCell$InnerThemeView.c()) {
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
            xle B0 = this.q3 == 1 ? yle.J : yle.B0();
            this.m3 = B0;
            ArrayList arrayList = this.p3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf >= 0 || (indexOf = this.o3.indexOf(this.m3) + arrayList.size()) >= 0) {
                this.j3.g1(indexOf, (i - nm.M(76.0f)) / 2);
            }
        }
    }

    public final void K1(xle xleVar, View view) {
        TLRPC.TL_theme tL_theme = xleVar.J;
        if (tL_theme != null) {
            if (!xleVar.Y) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.s3;
                if (eVar != null) {
                    eVar.presentFragment(new yoe(xleVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.q3 == 1 || xleVar.o()) ? "lastDarkTheme" : "lastDayTheme", xleVar.k());
        edit.commit();
        if (this.q3 == 1) {
            if (xleVar == yle.J) {
                return;
            }
            boolean z = yle.I == yle.J;
            yle.J = xleVar;
            if (z) {
                yle.l(true);
            }
        } else if (xleVar == yle.B0()) {
            return;
        } else {
            yle.K1(xleVar, false, -1, view);
        }
        M1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.e0.q3 == 1 ? yle.J : yle.B0()), true);
            }
        }
        y24.r(xleVar, xleVar.c0);
        if (this.q3 != 1) {
            yle.M1(this.s3);
        }
    }

    public abstract void M1();

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.a2) {
            if (i == ex7.b2) {
                this.k3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        xle xleVar = (xle) this.k3.get(str);
        if (xleVar != null) {
            this.k3.remove(str);
            if (this.l3.remove(xleVar) != null) {
                Utilities.e.b(new bfb((Object) this, (Object) xleVar, (Object) file, (byte) 15));
            } else {
                I1(xleVar);
            }
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            ex7.f(i).b(this, ex7.a2);
            ex7.f(i).b(this, ex7.b2);
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            ex7.f(i).n(this, ex7.a2);
            ex7.f(i).n(this, ex7.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.i3) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(20.0f) : 0), getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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

    public void L1(xle xleVar) {
    }
}
