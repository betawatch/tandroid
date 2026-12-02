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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class i81 extends FrameLayout implements xsb, po7 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final fb F;
    public x71 G;
    public final qd0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final aoc d;
    public final e e;
    public final ArrayList f;
    public p71 h;
    public final boc n;
    public final g81[] r;
    public w71 s;
    public int w;
    public final xpa x;
    public int y;

    public i81(Context context, e eVar, j15 j15Var, xpa xpaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        g81[] g81VarArr = new g81[5];
        this.r = g81VarArr;
        final byte b = 1;
        this.F = new fb(this, b);
        this.e = eVar;
        this.x = xpaVar;
        if (xpaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        g81VarArr[0] = new g81(ue6.M0(2131750753, null), 0, new y71(this));
        g81VarArr[1] = new g81(ue6.M0(2131748394, null), 1, new d81(this));
        g81VarArr[2] = new g81(ue6.M0(2131745129, null), 2, new a81(this));
        g81VarArr[3] = new g81(ue6.M0(2131748062, null), 3, new f81(this));
        int i = 0;
        while (true) {
            g81[] g81VarArr2 = this.r;
            if (i >= g81VarArr2.length) {
                break;
            }
            g81 g81Var = g81VarArr2[i];
            if (g81Var != null) {
                this.f.add(i, g81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        boc bocVar = xpaVar == null ? new boc(getContext(), null) : new zb9(context, eVar.getResourceProvider(), xpaVar);
        this.n = bocVar;
        bocVar.setAllowDisallowInterceptTouch(false);
        if (j15Var != null) {
            j15Var.c(bocVar);
        }
        addView(bocVar, vxe.d(-1, -1.0f, 48, 0.0f, (j15Var == null && xpaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        aoc k = bocVar.k(j15Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, vxe.c(48.0f, -1));
        if (j15Var != null) {
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        }
        addView(frameLayout, vxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        bocVar.setAdapter(new t71(this, context, j15Var, eVar, xpaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        cub.h(etb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, vxe.c(48.0f, -1));
        gl.U3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qd0 qd0Var = new qd0(true);
        this.a = qd0Var;
        imageView.setImageDrawable(qd0Var);
        int i2 = etb.y8;
        qd0Var.a(etb.w0(null, i2, false));
        int i3 = etb.z8;
        rf0 f0 = etb.f0(etb.w0(null, i3, false), 1, -1);
        ytb M = cub.M(i3);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M, null);
        imageView.setContentDescription(ue6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: q71
            public final /* synthetic */ i81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                i81 i81Var = this.b;
                switch (b3) {
                    case 0:
                        i81Var.G.H();
                        break;
                    default:
                        i81Var.G.clear();
                        break;
                }
            }
        });
        hn hnVar = new hn(context, true, true, true);
        hnVar.setTextSize(gl.M(18.0f));
        hnVar.setTypeface(gl.o());
        cub.U(hnVar, i2, null);
        linearLayout.addView(hnVar, vxe.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(hnVar);
        r7 r7Var = new r7(context, null, etb.w0(null, i3, false), etb.w0(null, i2, false), false, null);
        r7Var.setIcon(R.drawable.msg_clear);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            ytb M2 = cub.M(i3);
            r7Var.setBackground(background);
            cub.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            cub.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(ue6.M0(2131751555, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: q71
            public final /* synthetic */ i81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                i81 i81Var = this.b;
                switch (b3) {
                    case 0:
                        i81Var.G.H();
                        break;
                    default:
                        i81Var.G.clear();
                        break;
                }
            }
        });
    }

    public final ub9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof h81 ? ((h81) view).a : (ub9) view;
    }

    public final void b(o71 o71Var, z71 z71Var) {
        ub9 listView = getListView();
        if (z71Var.e == 2) {
            if (!(listView.getAdapter() instanceof a81)) {
                return;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            e eVar = this.e;
            r0.T1(null, eVar, null);
            w71 w71Var = this.s;
            if (w71Var == null) {
                w71Var = new w71(this);
                this.s = w71Var;
            }
            w71Var.a = listView;
            File file = o71Var.a;
            File file2 = o71Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new rr6(0, file2.getPath(), 0, o71Var.d == 1, 0, 0));
                PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
            } else {
                gl.t2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (z71Var.e == 3) {
            if (!MediaController.z().H(o71Var.f)) {
                MediaController.z().V(o71Var.f);
            } else if (MediaController.z().G()) {
                MediaController.z().V(o71Var.f);
            } else {
                MediaController.z().U(o71Var.f, true);
            }
        }
    }

    public final void c(b81 b81Var, d81 d81Var, ub9 ub9Var) {
        ArrayList arrayList = d81Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        w71 w71Var = this.s;
        if (w71Var == null) {
            w71Var = new w71(this);
            this.s = w71Var;
        }
        w71Var.a = ub9Var;
        if (arrayList.indexOf(b81Var) >= 0) {
            PhotoViewer.r0().o1(d81Var.r, arrayList.indexOf(b81Var), -1, false, this.s, null);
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
                g81[] g81VarArr = this.r;
                if (i >= g81VarArr.length) {
                    break;
                }
                g81 g81Var = g81VarArr[i];
                if (g81Var != null) {
                    if (g81Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(g81VarArr[i]);
                    } else if (g81VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(g81VarArr[i]);
                    } else if (g81VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(g81VarArr[i]);
                    } else if (g81VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(g81VarArr[i]);
                    } else if (g81VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(g81VarArr[i]);
                    } else if (g81VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(g81VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        boc bocVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) bocVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        xpa xpaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((g81) arrayList.get(i2)).b == ((g81) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                u71 u71Var = ((g81) arrayList2.get(i3)).c;
                ((g81) arrayList2.get(i3)).c.F();
            }
            if (xpaVar == null) {
                xpaVar.s();
                return;
            }
            return;
        }
        bocVar.D(xpaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (xpaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            boc bocVar = this.n;
            if (i >= bocVar.getViewPages().length) {
                return;
            }
            ub9 a = a(bocVar.getViewPages()[i]);
            if (a != null) {
                gl.W3(a);
            }
            i++;
        }
    }

    public ub9 getListView() {
        return a(this.n.getCurrentView());
    }

    public boc getViewPager() {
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

    public void setCacheModel(p71 p71Var) {
        this.h = p71Var;
        d();
    }

    public void setDelegate(x71 x71Var) {
        this.G = x71Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // xsb
    public final void updateColors() {
        try {
            this.a.a(etb.w0(null, etb.y8, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
