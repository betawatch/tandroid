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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class e91 extends FrameLayout implements tue, xo7 {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final jb I;
    public t81 J;
    public final ze0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final trf d;
    public final e e;
    public final ArrayList f;
    public l81 h;
    public final urf n;
    public final c91[] r;
    public s81 s;
    public int w;
    public final ona x;
    public int y;

    public e91(Context context, e eVar, j35 j35Var, ona onaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        c91[] c91VarArr = new c91[5];
        this.r = c91VarArr;
        final byte b = 1;
        this.I = new jb(this, b);
        this.e = eVar;
        this.x = onaVar;
        if (onaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        c91VarArr[0] = new c91(rf6.M0(2131750719, null), 0, new u81(this));
        c91VarArr[1] = new c91(rf6.M0(2131748257, null), 1, new z81(this));
        c91VarArr[2] = new c91(rf6.M0(2131744937, null), 2, new w81(this));
        c91VarArr[3] = new c91(rf6.M0(2131747920, null), 3, new b91(this));
        int i = 0;
        while (true) {
            c91[] c91VarArr2 = this.r;
            if (i >= c91VarArr2.length) {
                break;
            }
            c91 c91Var = c91VarArr2[i];
            if (c91Var != null) {
                this.f.add(i, c91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        urf urfVar = onaVar == null ? new urf(getContext(), null) : new tb9(context, eVar.getResourceProvider(), onaVar);
        this.n = urfVar;
        urfVar.setAllowDisallowInterceptTouch(false);
        if (j35Var != null) {
            j35Var.c(urfVar);
        }
        addView(urfVar, g2i.d(-1, -1.0f, 48, 0.0f, (j35Var == null && onaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        trf k = urfVar.k(j35Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, g2i.c(48.0f, -1));
        if (j35Var != null) {
            frameLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        }
        addView(frameLayout, g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        urfVar.setAdapter(new p81(this, context, j35Var, eVar, onaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        bwe.h(ave.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, g2i.c(48.0f, -1));
        pm.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ze0 ze0Var = new ze0(true);
        this.a = ze0Var;
        imageView.setImageDrawable(ze0Var);
        int i2 = ave.s8;
        ze0Var.a(ave.v0(null, i2, false));
        int i3 = ave.t8;
        rq9 d0 = ave.d0(ave.v0(null, i3, false), 1, -1);
        xve M = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        imageView.setContentDescription(rf6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: m81
            public final /* synthetic */ e91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                e91 e91Var = this.b;
                switch (b3) {
                    case 0:
                        e91Var.J.B1();
                        break;
                    default:
                        e91Var.J.clear();
                        break;
                }
            }
        });
        xo xoVar = new xo(context, true, true, true);
        xoVar.setTextSize(pm.M(18.0f));
        xoVar.setTypeface(pm.o());
        bwe.U(xoVar, i2, null);
        linearLayout.addView(xoVar, g2i.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(xoVar);
        t7 t7Var = new t7(context, null, ave.v0(null, i3, false), ave.v0(null, i2, false), false, null);
        t7Var.setIcon(R.drawable.msg_clear);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            xve M2 = bwe.M(i3);
            t7Var.setBackground(background);
            bwe.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            bwe.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(rf6.M0(2131751521, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: m81
            public final /* synthetic */ e91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                e91 e91Var = this.b;
                switch (b3) {
                    case 0:
                        e91Var.J.B1();
                        break;
                    default:
                        e91Var.J.clear();
                        break;
                }
            }
        });
    }

    public final rb9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof d91 ? ((d91) view).a : (rb9) view;
    }

    public final void b(k81 k81Var, v81 v81Var) {
        rb9 listView = getListView();
        if (v81Var.e == 2) {
            if (!(listView.getAdapter() instanceof w81)) {
                return;
            }
            PhotoViewer q0 = PhotoViewer.q0();
            e eVar = this.e;
            q0.U1(null, eVar, null);
            s81 s81Var = this.s;
            if (s81Var == null) {
                s81Var = new s81(this);
                this.s = s81Var;
            }
            s81Var.a = listView;
            File file = k81Var.a;
            File file2 = k81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ds6(0, file2.getPath(), 0, k81Var.d == 1, 0, 0));
                PhotoViewer.q0().p1(arrayList, 0, -1, false, this.s, null);
            } else {
                pm.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (v81Var.e == 3) {
            if (!MediaController.x().H(k81Var.f)) {
                MediaController.x().Q(k81Var.f);
            } else if (MediaController.x().G()) {
                MediaController.x().Q(k81Var.f);
            } else {
                MediaController.x().P(k81Var.f, true);
            }
        }
    }

    public final void c(x81 x81Var, z81 z81Var, rb9 rb9Var) {
        ArrayList arrayList = z81Var.e;
        PhotoViewer.q0().U1(null, this.e, null);
        s81 s81Var = this.s;
        if (s81Var == null) {
            s81Var = new s81(this);
            this.s = s81Var;
        }
        s81Var.a = rb9Var;
        if (arrayList.indexOf(x81Var) >= 0) {
            PhotoViewer.q0().p1(z81Var.r, arrayList.indexOf(x81Var), -1, false, this.s, null);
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
                c91[] c91VarArr = this.r;
                if (i >= c91VarArr.length) {
                    break;
                }
                c91 c91Var = c91VarArr[i];
                if (c91Var != null) {
                    if (c91Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(c91VarArr[i]);
                    } else if (c91VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(c91VarArr[i]);
                    } else if (c91VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(c91VarArr[i]);
                    } else if (c91VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(c91VarArr[i]);
                    } else if (c91VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(c91VarArr[i]);
                    } else if (c91VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(c91VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        urf urfVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) urfVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        ona onaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((c91) arrayList.get(i2)).b == ((c91) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                q81 q81Var = ((c91) arrayList2.get(i3)).c;
                ((c91) arrayList2.get(i3)).c.F();
            }
            if (onaVar == null) {
                onaVar.s();
                return;
            }
            return;
        }
        urfVar.B(onaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (onaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            urf urfVar = this.n;
            if (i >= urfVar.getViewPages().length) {
                return;
            }
            rb9 a = a(urfVar.getViewPages()[i]);
            if (a != null) {
                pm.a4(a);
            }
            i++;
        }
    }

    public rb9 getListView() {
        return a(this.n.getCurrentView());
    }

    public urf getViewPager() {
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

    public void setCacheModel(l81 l81Var) {
        this.h = l81Var;
        d();
    }

    public void setDelegate(t81 t81Var) {
        this.J = t81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.a.a(ave.v0(null, ave.s8, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
