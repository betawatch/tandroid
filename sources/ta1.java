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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ta1 extends FrameLayout implements ypd, qy7 {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final jb I;
    public ia1 J;
    public final yf0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final pne d;
    public final e e;
    public final ArrayList f;
    public aa1 h;
    public final qne n;
    public final ra1[] r;
    public ha1 s;
    public int w;
    public final l2b x;
    public int y;

    public ta1(Context context, e eVar, da5 da5Var, l2b l2bVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        ra1[] ra1VarArr = new ra1[5];
        this.r = ra1VarArr;
        final byte b = 1;
        this.I = new jb(this, b);
        this.e = eVar;
        this.x = l2bVar;
        if (l2bVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        ra1VarArr[0] = new ra1(oo6.M0(2131750719, null), 0, new ja1(this));
        ra1VarArr[1] = new ra1(oo6.M0(2131748290, null), 1, new oa1(this));
        ra1VarArr[2] = new ra1(oo6.M0(2131744970, null), 2, new la1(this));
        ra1VarArr[3] = new ra1(oo6.M0(2131747953, null), 3, new qa1(this));
        int i = 0;
        while (true) {
            ra1[] ra1VarArr2 = this.r;
            if (i >= ra1VarArr2.length) {
                break;
            }
            ra1 ra1Var = ra1VarArr2[i];
            if (ra1Var != null) {
                this.f.add(i, ra1Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        qne qneVar = l2bVar == null ? new qne(getContext(), null) : new sn9(context, eVar.getResourceProvider(), l2bVar);
        this.n = qneVar;
        qneVar.setAllowDisallowInterceptTouch(false);
        if (da5Var != null) {
            da5Var.c(qneVar);
        }
        addView(qneVar, hyg.d(-1, -1.0f, 48, 0.0f, (da5Var == null && l2bVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        pne k = qneVar.k(da5Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, hyg.c(48.0f, -1));
        if (da5Var != null) {
            frameLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        }
        addView(frameLayout, hyg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        qneVar.setAdapter(new ea1(this, context, da5Var, eVar, l2bVar));
        LinearLayout linearLayout = new LinearLayout(context);
        hrd.h(fqd.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, hyg.c(48.0f, -1));
        an.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        yf0 yf0Var = new yf0(true);
        this.a = yf0Var;
        imageView.setImageDrawable(yf0Var);
        int i2 = fqd.s8;
        yf0Var.a(fqd.v0(null, i2, false));
        int i3 = fqd.t8;
        f3a d0 = fqd.d0(fqd.v0(null, i3, false), 1, -1);
        drd M = hrd.M(i3);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, M, null);
        imageView.setContentDescription(oo6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(an.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ba1
            public final /* synthetic */ ta1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ta1 ta1Var = this.b;
                switch (b3) {
                    case 0:
                        ta1Var.J.m0();
                        break;
                    default:
                        ta1Var.J.clear();
                        break;
                }
            }
        });
        ip ipVar = new ip(context, true, true, true);
        ipVar.setTextSize(an.M(18.0f));
        ipVar.setTypeface(an.o());
        hrd.U(ipVar, i2, null);
        linearLayout.addView(ipVar, hyg.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(ipVar);
        t7 t7Var = new t7(context, null, fqd.v0(null, i3, false), fqd.v0(null, i2, false), false, null);
        t7Var.setIcon(R.drawable.msg_clear);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            drd M2 = hrd.M(i3);
            t7Var.setBackground(background);
            hrd.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            hrd.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(oo6.M0(2131751521, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(an.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ba1
            public final /* synthetic */ ta1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ta1 ta1Var = this.b;
                switch (b3) {
                    case 0:
                        ta1Var.J.m0();
                        break;
                    default:
                        ta1Var.J.clear();
                        break;
                }
            }
        });
    }

    public final pn9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof sa1 ? ((sa1) view).a : (pn9) view;
    }

    public final void b(z91 z91Var, ka1 ka1Var) {
        pn9 listView = getListView();
        if (ka1Var.e == 2) {
            if (!(listView.getAdapter() instanceof la1)) {
                return;
            }
            PhotoViewer s0 = PhotoViewer.s0();
            e eVar = this.e;
            s0.U1(null, eVar, null);
            ha1 ha1Var = this.s;
            if (ha1Var == null) {
                ha1Var = new ha1(this);
                this.s = ha1Var;
            }
            ha1Var.a = listView;
            File file = z91Var.a;
            File file2 = z91Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new f17(0, file2.getPath(), 0, z91Var.d == 1, 0, 0));
                PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
            } else {
                an.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (ka1Var.e == 3) {
            if (!MediaController.x().H(z91Var.f)) {
                MediaController.x().Q(z91Var.f);
            } else if (MediaController.x().G()) {
                MediaController.x().Q(z91Var.f);
            } else {
                MediaController.x().P(z91Var.f, true);
            }
        }
    }

    public final void c(ma1 ma1Var, oa1 oa1Var, pn9 pn9Var) {
        ArrayList arrayList = oa1Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        ha1 ha1Var = this.s;
        if (ha1Var == null) {
            ha1Var = new ha1(this);
            this.s = ha1Var;
        }
        ha1Var.a = pn9Var;
        if (arrayList.indexOf(ma1Var) >= 0) {
            PhotoViewer.s0().p1(oa1Var.r, arrayList.indexOf(ma1Var), -1, false, this.s, null);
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
                ra1[] ra1VarArr = this.r;
                if (i >= ra1VarArr.length) {
                    break;
                }
                ra1 ra1Var = ra1VarArr[i];
                if (ra1Var != null) {
                    if (ra1Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(ra1VarArr[i]);
                    } else if (ra1VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(ra1VarArr[i]);
                    } else if (ra1VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(ra1VarArr[i]);
                    } else if (ra1VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(ra1VarArr[i]);
                    } else if (ra1VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(ra1VarArr[i]);
                    } else if (ra1VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(ra1VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        qne qneVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) qneVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        l2b l2bVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ra1) arrayList.get(i2)).b == ((ra1) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                fa1 fa1Var = ((ra1) arrayList2.get(i3)).c;
                ((ra1) arrayList2.get(i3)).c.F();
            }
            if (l2bVar == null) {
                l2bVar.s();
                return;
            }
            return;
        }
        qneVar.D(l2bVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (l2bVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            qne qneVar = this.n;
            if (i >= qneVar.getViewPages().length) {
                return;
            }
            pn9 a = a(qneVar.getViewPages()[i]);
            if (a != null) {
                an.a4(a);
            }
            i++;
        }
    }

    public pn9 getListView() {
        return a(this.n.getCurrentView());
    }

    public qne getViewPager() {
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

    public void setCacheModel(aa1 aa1Var) {
        this.h = aa1Var;
        d();
    }

    public void setDelegate(ia1 ia1Var) {
        this.J = ia1Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.a.a(fqd.v0(null, fqd.s8, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
