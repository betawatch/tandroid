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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class f extends oo9 implements a38 {
    public static final byte[] t3 = new byte[1024];
    public boolean i3;
    public final yt j3;
    public final HashMap k3;
    public final HashMap l3;
    public nrd m3;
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
            qsd.h(ord.b5, null, this);
        } else {
            qsd.h(ord.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        yt ytVar = new yt((byte) 18);
        this.j3 = ytVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        ytVar.i1(0);
        setLayoutManager(ytVar);
        e eVar2 = new e(this, context);
        this.n3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new co9() { // from class: org.telegram.ui.Cells.a
            @Override // co9
            public final void e(int i2, View view) {
                nrd nrdVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.K1(nrdVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - an.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new eo9() { // from class: org.telegram.ui.Cells.b
            @Override // eo9
            public final boolean e(int i2, View view) {
                f.this.L1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void I1(nrd nrdVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == nrdVar && themesHorizontalListCell$InnerThemeView.c()) {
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
            nrd B0 = this.q3 == 1 ? ord.J : ord.B0();
            this.m3 = B0;
            ArrayList arrayList = this.p3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf >= 0 || (indexOf = this.o3.indexOf(this.m3) + arrayList.size()) >= 0) {
                this.j3.g1(indexOf, (i - an.M(76.0f)) / 2);
            }
        }
    }

    public final void K1(nrd nrdVar, View view) {
        TLRPC.TL_theme tL_theme = nrdVar.J;
        if (tL_theme != null) {
            if (!nrdVar.Y) {
                return;
            }
            if (tL_theme.document == null) {
                org.telegram.ui.ActionBar.e eVar = this.s3;
                if (eVar != null) {
                    eVar.presentFragment(new tud(nrdVar, null, true));
                    return;
                }
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        edit.putString((this.q3 == 1 || nrdVar.o()) ? "lastDarkTheme" : "lastDayTheme", nrdVar.k());
        edit.commit();
        if (this.q3 == 1) {
            if (nrdVar == ord.J) {
                return;
            }
            boolean z = ord.I == ord.J;
            ord.J = nrdVar;
            if (z) {
                ord.l(true);
            }
        } else if (nrdVar == ord.B0()) {
            return;
        } else {
            ord.K1(nrdVar, false, -1, view);
        }
        M1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                themesHorizontalListCell$InnerThemeView.a.a(themesHorizontalListCell$InnerThemeView.b == (themesHorizontalListCell$InnerThemeView.e0.q3 == 1 ? ord.J : ord.B0()), true);
            }
        }
        b64.r(nrdVar, nrdVar.c0);
        if (this.q3 != 1) {
            ord.M1(this.s3);
        }
    }

    public abstract void M1();

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.a2) {
            if (i == e38.b2) {
                this.k3.remove((String) objArr[0]);
                return;
            }
            return;
        }
        String str = (String) objArr[0];
        File file = (File) objArr[1];
        nrd nrdVar = (nrd) this.k3.get(str);
        if (nrdVar != null) {
            this.k3.remove(str);
            if (this.l3.remove(nrdVar) != null) {
                Utilities.e.b(new yob((Object) this, (Object) nrdVar, (Object) file, (byte) 14));
            } else {
                I1(nrdVar);
            }
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            e38.f(i).b(this, e38.a2);
            e38.f(i).b(this, e38.b2);
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            e38.f(i).n(this, e38.a2);
            e38.f(i).n(this, e38.b2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.i3) {
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(20.0f) : 0), getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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

    public void L1(nrd nrdVar) {
    }
}
