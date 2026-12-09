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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class g91 extends FrameLayout implements fwb, er7 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final jb F;
    public v81 G;
    public final oe0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final lrc d;
    public final e e;
    public final ArrayList f;
    public m81 h;
    public final mrc n;
    public final e91[] r;
    public t81 s;
    public int w;
    public final cta x;
    public int y;

    public g91(Context context, e eVar, y35 y35Var, cta ctaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        e91[] e91VarArr = new e91[5];
        this.r = e91VarArr;
        final byte b = 1;
        this.F = new jb(this, b);
        this.e = eVar;
        this.x = ctaVar;
        if (ctaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        e91VarArr[0] = new e91(kh6.M0(2131750754, null), 0, new w81(this));
        e91VarArr[1] = new e91(kh6.M0(2131748386, null), 1, new b91(this));
        e91VarArr[2] = new e91(kh6.M0(2131745078, null), 2, new y81(this));
        e91VarArr[3] = new e91(kh6.M0(2131748054, null), 3, new d91(this));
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
        mrc mrcVar = ctaVar == null ? new mrc(getContext(), null) : new kf9(context, eVar.getResourceProvider(), ctaVar);
        this.n = mrcVar;
        mrcVar.setAllowDisallowInterceptTouch(false);
        if (y35Var != null) {
            y35Var.c(mrcVar);
        }
        addView(mrcVar, k1f.d(-1, -1.0f, 48, 0.0f, (y35Var == null && ctaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        lrc k = mrcVar.k(y35Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, k1f.c(48.0f, -1));
        if (y35Var != null) {
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        }
        addView(frameLayout, k1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        mrcVar.setAdapter(new q81(this, context, y35Var, eVar, ctaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        lxb.h(nwb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, k1f.c(48.0f, -1));
        bm.W3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        oe0 oe0Var = new oe0(true);
        this.a = oe0Var;
        imageView.setImageDrawable(oe0Var);
        int i2 = nwb.y8;
        oe0Var.a(nwb.x0(null, i2, false));
        int i3 = nwb.z8;
        pg0 f0 = nwb.f0(nwb.x0(null, i3, false), 1, -1);
        hxb M = lxb.M(i3);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(kh6.M0(2131751999, null));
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
                        g91Var.G.y();
                        break;
                    default:
                        g91Var.G.clear();
                        break;
                }
            }
        });
        io ioVar = new io(context, true, true, true);
        ioVar.setTextSize(bm.M(18.0f));
        ioVar.setTypeface(bm.o());
        lxb.U(ioVar, i2, null);
        linearLayout.addView(ioVar, k1f.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(ioVar);
        t7 t7Var = new t7(context, null, nwb.x0(null, i3, false), nwb.x0(null, i2, false), false, null);
        t7Var.setIcon(R.drawable.msg_clear);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            hxb M2 = lxb.M(i3);
            t7Var.setBackground(background);
            lxb.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            lxb.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(kh6.M0(2131751556, null));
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
                        g91Var.G.y();
                        break;
                    default:
                        g91Var.G.clear();
                        break;
                }
            }
        });
    }

    public final hf9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof f91 ? ((f91) view).a : (hf9) view;
    }

    public final void b(l81 l81Var, x81 x81Var) {
        hf9 listView = getListView();
        if (x81Var.e == 2) {
            if (!(listView.getAdapter() instanceof y81)) {
                return;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            e eVar = this.e;
            r0.T1(null, eVar, null);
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
                arrayList.add(new hu6(0, file2.getPath(), 0, l81Var.d == 1, 0, 0));
                PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
            } else {
                bm.v2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (x81Var.e == 3) {
            if (!MediaController.z().H(l81Var.f)) {
                MediaController.z().V(l81Var.f);
            } else if (MediaController.z().G()) {
                MediaController.z().V(l81Var.f);
            } else {
                MediaController.z().U(l81Var.f, true);
            }
        }
    }

    public final void c(z81 z81Var, b91 b91Var, hf9 hf9Var) {
        ArrayList arrayList = b91Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        t81 t81Var = this.s;
        if (t81Var == null) {
            t81Var = new t81(this);
            this.s = t81Var;
        }
        t81Var.a = hf9Var;
        if (arrayList.indexOf(z81Var) >= 0) {
            PhotoViewer.r0().o1(b91Var.r, arrayList.indexOf(z81Var), -1, false, this.s, null);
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
        mrc mrcVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) mrcVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        cta ctaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((e91) arrayList.get(i2)).b == ((e91) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                r81 r81Var = ((e91) arrayList2.get(i3)).c;
                ((e91) arrayList2.get(i3)).c.F();
            }
            if (ctaVar == null) {
                ctaVar.s();
                return;
            }
            return;
        }
        mrcVar.D(ctaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (ctaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            mrc mrcVar = this.n;
            if (i >= mrcVar.getViewPages().length) {
                return;
            }
            hf9 a = a(mrcVar.getViewPages()[i]);
            if (a != null) {
                bm.Y3(a);
            }
            i++;
        }
    }

    public hf9 getListView() {
        return a(this.n.getCurrentView());
    }

    public mrc getViewPager() {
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

    @Override // fwb
    public final void updateColors() {
        try {
            this.a.a(nwb.x0(null, nwb.y8, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
