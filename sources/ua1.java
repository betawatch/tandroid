// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ua1 extends FrameLayout implements hrd, ez7 {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final jb I;
    public ja1 J;
    public final yf0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final epe d;
    public final e e;
    public final ArrayList f;
    public ba1 h;
    public final fpe n;
    public final sa1[] r;
    public ia1 s;
    public int w;
    public final k3b x;
    public int y;

    public ua1(Context context, e eVar, ea5 ea5Var, k3b k3bVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        sa1[] sa1VarArr = new sa1[5];
        this.r = sa1VarArr;
        final byte b = 1;
        this.I = new jb(this, b);
        this.e = eVar;
        this.x = k3bVar;
        if (k3bVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        sa1VarArr[0] = new sa1(qo6.M0(2131750719, null), 0, new ka1(this));
        sa1VarArr[1] = new sa1(qo6.M0(2131748290, null), 1, new pa1(this));
        sa1VarArr[2] = new sa1(qo6.M0(2131744970, null), 2, new ma1(this));
        sa1VarArr[3] = new sa1(qo6.M0(2131747953, null), 3, new ra1(this));
        int i = 0;
        while (true) {
            sa1[] sa1VarArr2 = this.r;
            if (i >= sa1VarArr2.length) {
                break;
            }
            sa1 sa1Var = sa1VarArr2[i];
            if (sa1Var != null) {
                this.f.add(i, sa1Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        fpe fpeVar = k3bVar == null ? new fpe(getContext(), null) : new ro9(context, eVar.getResourceProvider(), k3bVar);
        this.n = fpeVar;
        fpeVar.setAllowDisallowInterceptTouch(false);
        if (ea5Var != null) {
            ea5Var.c(fpeVar);
        }
        addView(fpeVar, tzg.d(-1, -1.0f, 48, 0.0f, (ea5Var == null && k3bVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        epe k = fpeVar.k(ea5Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, tzg.c(48.0f, -1));
        if (ea5Var != null) {
            frameLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        }
        addView(frameLayout, tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        fpeVar.setAdapter(new fa1(this, context, ea5Var, eVar, k3bVar));
        LinearLayout linearLayout = new LinearLayout(context);
        qsd.h(ord.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, tzg.c(48.0f, -1));
        an.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        yf0 yf0Var = new yf0(true);
        this.a = yf0Var;
        imageView.setImageDrawable(yf0Var);
        int i2 = ord.s8;
        yf0Var.a(ord.v0(null, i2, false));
        int i3 = ord.t8;
        e4a d0 = ord.d0(ord.v0(null, i3, false), 1, -1);
        msd M = qsd.M(i3);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, null);
        imageView.setContentDescription(qo6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(an.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ca1
            public final /* synthetic */ ua1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ua1 ua1Var = this.b;
                switch (b3) {
                    case 0:
                        ua1Var.J.l0();
                        break;
                    default:
                        ua1Var.J.clear();
                        break;
                }
            }
        });
        ip ipVar = new ip(context, true, true, true);
        ipVar.setTextSize(an.M(18.0f));
        ipVar.setTypeface(an.o());
        qsd.U(ipVar, i2, null);
        linearLayout.addView(ipVar, tzg.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(ipVar);
        t7 t7Var = new t7(context, null, ord.v0(null, i3, false), ord.v0(null, i2, false), false, null);
        t7Var.setIcon(R.drawable.msg_clear);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            msd M2 = qsd.M(i3);
            t7Var.setBackground(background);
            qsd.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            qsd.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(qo6.M0(2131751521, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(an.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ca1
            public final /* synthetic */ ua1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ua1 ua1Var = this.b;
                switch (b3) {
                    case 0:
                        ua1Var.J.l0();
                        break;
                    default:
                        ua1Var.J.clear();
                        break;
                }
            }
        });
    }

    public final oo9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof ta1 ? ((ta1) view).a : (oo9) view;
    }

    public final void b(aa1 aa1Var, la1 la1Var) {
        oo9 listView = getListView();
        if (la1Var.e == 2) {
            if (!(listView.getAdapter() instanceof ma1)) {
                return;
            }
            PhotoViewer s0 = PhotoViewer.s0();
            e eVar = this.e;
            s0.U1(null, eVar, null);
            ia1 ia1Var = this.s;
            if (ia1Var == null) {
                ia1Var = new ia1(this);
                this.s = ia1Var;
            }
            ia1Var.a = listView;
            File file = aa1Var.a;
            File file2 = aa1Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new t17(0, file2.getPath(), 0, aa1Var.d == 1, 0, 0));
                PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
            } else {
                an.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (la1Var.e == 3) {
            if (!MediaController.x().H(aa1Var.f)) {
                MediaController.x().Q(aa1Var.f);
            } else if (MediaController.x().G()) {
                MediaController.x().Q(aa1Var.f);
            } else {
                MediaController.x().P(aa1Var.f, true);
            }
        }
    }

    public final void c(na1 na1Var, pa1 pa1Var, oo9 oo9Var) {
        ArrayList arrayList = pa1Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        ia1 ia1Var = this.s;
        if (ia1Var == null) {
            ia1Var = new ia1(this);
            this.s = ia1Var;
        }
        ia1Var.a = oo9Var;
        if (arrayList.indexOf(na1Var) >= 0) {
            PhotoViewer.s0().p1(pa1Var.r, arrayList.indexOf(na1Var), -1, false, this.s, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8 A[LOOP:2: B:65:0x00f2->B:67:0x00f8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.h != null) {
            int i = 0;
            while (true) {
                sa1[] sa1VarArr = this.r;
                if (i >= sa1VarArr.length) {
                    break;
                }
                sa1 sa1Var = sa1VarArr[i];
                if (sa1Var != null) {
                    if (sa1Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(sa1VarArr[i]);
                    } else if (sa1VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(sa1VarArr[i]);
                    } else if (sa1VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(sa1VarArr[i]);
                    } else if (sa1VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(sa1VarArr[i]);
                    } else if (sa1VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(sa1VarArr[i]);
                    } else if (sa1VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(sa1VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        fpe fpeVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) fpeVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        k3b k3bVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((sa1) arrayList.get(i2)).b == ((sa1) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                ga1 ga1Var = ((sa1) arrayList2.get(i3)).c;
                ((sa1) arrayList2.get(i3)).c.F();
            }
            if (k3bVar == null) {
                k3bVar.s();
                return;
            }
            return;
        }
        fpeVar.D(k3bVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (k3bVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            fpe fpeVar = this.n;
            if (i >= fpeVar.getViewPages().length) {
                return;
            }
            oo9 a = a(fpeVar.getViewPages()[i]);
            if (a != null) {
                an.a4(a);
            }
            i++;
        }
    }

    public oo9 getListView() {
        return a(this.n.getCurrentView());
    }

    public fpe getViewPager() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.I);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.I);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    public void setCacheModel(ba1 ba1Var) {
        this.h = ba1Var;
        d();
    }

    public void setDelegate(ja1 ja1Var) {
        this.J = ja1Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.a.a(ord.v0(null, ord.s8, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
