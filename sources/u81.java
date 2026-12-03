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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class u81 extends FrameLayout implements ptb, fp7 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final gb F;
    public j81 G;
    public final de0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final voc d;
    public final e e;
    public final ArrayList f;
    public b81 h;
    public final woc n;
    public final s81[] r;
    public i81 s;
    public int w;
    public final nqa x;
    public int y;

    public u81(Context context, e eVar, e25 e25Var, nqa nqaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        s81[] s81VarArr = new s81[5];
        this.r = s81VarArr;
        final byte b = 1;
        this.F = new gb(this, b);
        this.e = eVar;
        this.x = nqaVar;
        if (nqaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        s81VarArr[0] = new s81(pf6.M0(2131750753, null), 0, new k81(this));
        s81VarArr[1] = new s81(pf6.M0(2131748394, null), 1, new p81(this));
        s81VarArr[2] = new s81(pf6.M0(2131745129, null), 2, new m81(this));
        s81VarArr[3] = new s81(pf6.M0(2131748062, null), 3, new r81(this));
        int i = 0;
        while (true) {
            s81[] s81VarArr2 = this.r;
            if (i >= s81VarArr2.length) {
                break;
            }
            s81 s81Var = s81VarArr2[i];
            if (s81Var != null) {
                this.f.add(i, s81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        woc wocVar = nqaVar == null ? new woc(getContext(), null) : new qc9(context, eVar.getResourceProvider(), nqaVar);
        this.n = wocVar;
        wocVar.setAllowDisallowInterceptTouch(false);
        if (e25Var != null) {
            e25Var.c(wocVar);
        }
        addView(wocVar, tye.d(-1, -1.0f, 48, 0.0f, (e25Var == null && nqaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        voc k = wocVar.k(e25Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, tye.c(48.0f, -1));
        if (e25Var != null) {
            frameLayout.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        }
        addView(frameLayout, tye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        wocVar.setAdapter(new f81(this, context, e25Var, eVar, nqaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        vub.h(xtb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, tye.c(48.0f, -1));
        ol.U3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        de0 de0Var = new de0(true);
        this.a = de0Var;
        imageView.setImageDrawable(de0Var);
        int i2 = xtb.y8;
        de0Var.a(xtb.w0(null, i2, false));
        int i3 = xtb.z8;
        eg0 f0 = xtb.f0(xtb.w0(null, i3, false), 1, -1);
        rub M = vub.M(i3);
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, M, null);
        imageView.setContentDescription(pf6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(ol.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c81
            public final /* synthetic */ u81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                u81 u81Var = this.b;
                switch (b3) {
                    case 0:
                        u81Var.G.w();
                        break;
                    default:
                        u81Var.G.clear();
                        break;
                }
            }
        });
        un unVar = new un(context, true, true, true);
        unVar.setTextSize(ol.M(18.0f));
        unVar.setTypeface(ol.o());
        vub.U(unVar, i2, null);
        linearLayout.addView(unVar, tye.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(unVar);
        r7 r7Var = new r7(context, null, xtb.w0(null, i3, false), xtb.w0(null, i2, false), false, null);
        r7Var.setIcon(R.drawable.msg_clear);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            rub M2 = vub.M(i3);
            r7Var.setBackground(background);
            vub.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            vub.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(pf6.M0(2131751555, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(ol.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: c81
            public final /* synthetic */ u81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                u81 u81Var = this.b;
                switch (b3) {
                    case 0:
                        u81Var.G.w();
                        break;
                    default:
                        u81Var.G.clear();
                        break;
                }
            }
        });
    }

    public final mc9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof t81 ? ((t81) view).a : (mc9) view;
    }

    public final void b(a81 a81Var, l81 l81Var) {
        mc9 listView = getListView();
        if (l81Var.e == 2) {
            if (!(listView.getAdapter() instanceof m81)) {
                return;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            e eVar = this.e;
            r0.T1(null, eVar, null);
            i81 i81Var = this.s;
            if (i81Var == null) {
                i81Var = new i81(this);
                this.s = i81Var;
            }
            i81Var.a = listView;
            File file = a81Var.a;
            File file2 = a81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ls6(0, file2.getPath(), 0, a81Var.d == 1, 0, 0));
                PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
            } else {
                ol.t2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (l81Var.e == 3) {
            if (!MediaController.y().G(a81Var.f)) {
                MediaController.y().U(a81Var.f);
            } else if (MediaController.y().F()) {
                MediaController.y().U(a81Var.f);
            } else {
                MediaController.y().T(a81Var.f, true);
            }
        }
    }

    public final void c(n81 n81Var, p81 p81Var, mc9 mc9Var) {
        ArrayList arrayList = p81Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        i81 i81Var = this.s;
        if (i81Var == null) {
            i81Var = new i81(this);
            this.s = i81Var;
        }
        i81Var.a = mc9Var;
        if (arrayList.indexOf(n81Var) >= 0) {
            PhotoViewer.r0().o1(p81Var.r, arrayList.indexOf(n81Var), -1, false, this.s, null);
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
                s81[] s81VarArr = this.r;
                if (i >= s81VarArr.length) {
                    break;
                }
                s81 s81Var = s81VarArr[i];
                if (s81Var != null) {
                    if (s81Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(s81VarArr[i]);
                    } else if (s81VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(s81VarArr[i]);
                    } else if (s81VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(s81VarArr[i]);
                    } else if (s81VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(s81VarArr[i]);
                    } else if (s81VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(s81VarArr[i]);
                    } else if (s81VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(s81VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        woc wocVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) wocVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        nqa nqaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((s81) arrayList.get(i2)).b == ((s81) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                g81 g81Var = ((s81) arrayList2.get(i3)).c;
                ((s81) arrayList2.get(i3)).c.F();
            }
            if (nqaVar == null) {
                nqaVar.s();
                return;
            }
            return;
        }
        wocVar.C(nqaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (nqaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            woc wocVar = this.n;
            if (i >= wocVar.getViewPages().length) {
                return;
            }
            mc9 a = a(wocVar.getViewPages()[i]);
            if (a != null) {
                ol.W3(a);
            }
            i++;
        }
    }

    public mc9 getListView() {
        return a(this.n.getCurrentView());
    }

    public woc getViewPager() {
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

    public void setCacheModel(b81 b81Var) {
        this.h = b81Var;
        d();
    }

    public void setDelegate(j81 j81Var) {
        this.G = j81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.a.a(xtb.w0(null, xtb.y8, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
