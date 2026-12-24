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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class g91 extends FrameLayout implements h0c, vs7 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final jb F;
    public v81 G;
    public final pe0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final nwc d;
    public final e e;
    public final ArrayList f;
    public m81 h;
    public final owc n;
    public final e91[] r;
    public t81 s;
    public int w;
    public final bwa x;
    public int y;

    public g91(Context context, e eVar, x45 x45Var, bwa bwaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        e91[] e91VarArr = new e91[5];
        this.r = e91VarArr;
        final byte b = 1;
        this.F = new jb(this, b);
        this.e = eVar;
        this.x = bwaVar;
        if (bwaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        e91VarArr[0] = new e91(wi6.M0(2131750752, null), 0, new w81(this));
        e91VarArr[1] = new e91(wi6.M0(2131748320, null), 1, new b91(this));
        e91VarArr[2] = new e91(wi6.M0(2131744998, null), 2, new y81(this));
        e91VarArr[3] = new e91(wi6.M0(2131747981, null), 3, new d91(this));
        int i = 0;
        while (true) {
            e91[] e91VarArr2 = this.r;
            if (i >= e91VarArr2.length) {
                break;
            }
            e91 e91Var = e91VarArr2[i];
            if (e91Var != null) {
                this.f.add(i, e91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        owc owcVar = bwaVar == null ? new owc(getContext(), null) : new ei9(context, eVar.getResourceProvider(), bwaVar);
        this.n = owcVar;
        owcVar.setAllowDisallowInterceptTouch(false);
        if (x45Var != null) {
            x45Var.c(owcVar);
        }
        addView(owcVar, n6f.d(-1, -1.0f, 48, 0.0f, (x45Var == null && bwaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        nwc n = owcVar.n(x45Var != null ? -2 : 3, true);
        this.d = n;
        frameLayout.addView(n, n6f.c(48.0f, -1));
        if (x45Var != null) {
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        }
        addView(frameLayout, n6f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        owcVar.setAdapter(new q81(this, context, x45Var, eVar, bwaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        r1c.h(p0c.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, n6f.c(48.0f, -1));
        bm.X3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        pe0 pe0Var = new pe0(true);
        this.a = pe0Var;
        imageView.setImageDrawable(pe0Var);
        int i2 = p0c.s8;
        pe0Var.a(p0c.v0(null, i2, false));
        int i3 = p0c.t8;
        tx9 d0 = p0c.d0(p0c.v0(null, i3, false), 1, -1);
        n1c M = r1c.M(i3);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M, null);
        imageView.setContentDescription(wi6.M0(2131751997, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: n81
            public final /* synthetic */ g91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                g91 g91Var = this.b;
                switch (b3) {
                    case 0:
                        g91Var.G.s();
                        break;
                    default:
                        g91Var.G.clear();
                        break;
                }
            }
        });
        jo joVar = new jo(context, true, true, true);
        joVar.setTextSize(bm.M(18.0f));
        joVar.setTypeface(bm.o());
        r1c.U(joVar, i2, null);
        linearLayout.addView(joVar, n6f.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(joVar);
        t7 t7Var = new t7(context, null, p0c.v0(null, i3, false), p0c.v0(null, i2, false), false, null);
        t7Var.setIcon(R.drawable.msg_clear);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            n1c M2 = r1c.M(i3);
            t7Var.setBackground(background);
            r1c.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            r1c.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(wi6.M0(2131751554, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: n81
            public final /* synthetic */ g91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                g91 g91Var = this.b;
                switch (b3) {
                    case 0:
                        g91Var.G.s();
                        break;
                    default:
                        g91Var.G.clear();
                        break;
                }
            }
        });
    }

    public final bi9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof f91 ? ((f91) view).a : (bi9) view;
    }

    public final void b(l81 l81Var, x81 x81Var) {
        bi9 listView = getListView();
        if (x81Var.e == 2) {
            if (!(listView.getAdapter() instanceof y81)) {
                return;
            }
            PhotoViewer s0 = PhotoViewer.s0();
            e eVar = this.e;
            s0.U1(null, eVar, null);
            t81 t81Var = this.s;
            if (t81Var == null) {
                t81Var = new t81(this);
                this.s = t81Var;
            }
            t81Var.a = listView;
            File file = l81Var.a;
            File file2 = l81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new xv6(0, file2.getPath(), 0, l81Var.d == 1, 0, 0));
                PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
            } else {
                bm.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (x81Var.e == 3) {
            if (!MediaController.y().H(l81Var.f)) {
                MediaController.y().Q(l81Var.f);
            } else if (MediaController.y().G()) {
                MediaController.y().Q(l81Var.f);
            } else {
                MediaController.y().P(l81Var.f, true);
            }
        }
    }

    public final void c(z81 z81Var, b91 b91Var, bi9 bi9Var) {
        ArrayList arrayList = b91Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        t81 t81Var = this.s;
        if (t81Var == null) {
            t81Var = new t81(this);
            this.s = t81Var;
        }
        t81Var.a = bi9Var;
        if (arrayList.indexOf(z81Var) >= 0) {
            PhotoViewer.s0().p1(b91Var.r, arrayList.indexOf(z81Var), -1, false, this.s, null);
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
                e91[] e91VarArr = this.r;
                if (i >= e91VarArr.length) {
                    break;
                }
                e91 e91Var = e91VarArr[i];
                if (e91Var != null) {
                    if (e91Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(e91VarArr[i]);
                    } else if (e91VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(e91VarArr[i]);
                    } else if (e91VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(e91VarArr[i]);
                    } else if (e91VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(e91VarArr[i]);
                    } else if (e91VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(e91VarArr[i]);
                    } else if (e91VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(e91VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        owc owcVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) owcVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        bwa bwaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((e91) arrayList.get(i2)).b == ((e91) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                r81 r81Var = ((e91) arrayList2.get(i3)).c;
                ((e91) arrayList2.get(i3)).c.F();
            }
            if (bwaVar == null) {
                bwaVar.s();
                return;
            }
            return;
        }
        owcVar.D(bwaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (bwaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            owc owcVar = this.n;
            if (i >= owcVar.getViewPages().length) {
                return;
            }
            bi9 a = a(owcVar.getViewPages()[i]);
            if (a != null) {
                bm.Z3(a);
            }
            i++;
        }
    }

    public bi9 getListView() {
        return a(this.n.getCurrentView());
    }

    public owc getViewPager() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.F);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.F);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    public void setCacheModel(m81 m81Var) {
        this.h = m81Var;
        d();
    }

    public void setDelegate(v81 v81Var) {
        this.G = v81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.a.a(p0c.v0(null, p0c.s8, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
