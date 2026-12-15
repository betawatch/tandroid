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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class j91 extends FrameLayout implements zxb, tr7 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final jb F;
    public y81 G;
    public final pe0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final gtc d;
    public final e e;
    public final ArrayList f;
    public p81 h;
    public final htc n;
    public final h91[] r;
    public w81 s;
    public int w;
    public final kua x;
    public int y;

    public j91(Context context, e eVar, o45 o45Var, kua kuaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        h91[] h91VarArr = new h91[5];
        this.r = h91VarArr;
        final byte b = 1;
        this.F = new jb(this, b);
        this.e = eVar;
        this.x = kuaVar;
        if (kuaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        h91VarArr[0] = new h91(ki6.M0(2131750755, null), 0, new z81(this));
        h91VarArr[1] = new h91(ki6.M0(2131748369, null), 1, new e91(this));
        h91VarArr[2] = new h91(ki6.M0(2131745048, null), 2, new b91(this));
        h91VarArr[3] = new h91(ki6.M0(2131748030, null), 3, new g91(this));
        int i = 0;
        while (true) {
            h91[] h91VarArr2 = this.r;
            if (i >= h91VarArr2.length) {
                break;
            }
            h91 h91Var = h91VarArr2[i];
            if (h91Var != null) {
                this.f.add(i, h91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        htc htcVar = kuaVar == null ? new htc(getContext(), null) : new jg9(context, eVar.getResourceProvider(), kuaVar);
        this.n = htcVar;
        htcVar.setAllowDisallowInterceptTouch(false);
        if (o45Var != null) {
            o45Var.c(htcVar);
        }
        addView(htcVar, l3f.d(-1, -1.0f, 48, 0.0f, (o45Var == null && kuaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        gtc l = htcVar.l(o45Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, l3f.c(48.0f, -1));
        if (o45Var != null) {
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        }
        addView(frameLayout, l3f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        htcVar.setAdapter(new t81(this, context, o45Var, eVar, kuaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        izb.h(gyb.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, l3f.c(48.0f, -1));
        bm.W3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        pe0 pe0Var = new pe0(true);
        this.a = pe0Var;
        imageView.setImageDrawable(pe0Var);
        int i2 = gyb.s8;
        pe0Var.a(gyb.v0(null, i2, false));
        int i3 = gyb.t8;
        zv9 c0 = gyb.c0(gyb.v0(null, i3, false), 1, -1);
        ezb M = izb.M(i3);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, null);
        imageView.setContentDescription(ki6.M0(2131752000, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: q81
            public final /* synthetic */ j91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                j91 j91Var = this.b;
                switch (b3) {
                    case 0:
                        j91Var.G.w();
                        break;
                    default:
                        j91Var.G.clear();
                        break;
                }
            }
        });
        jo joVar = new jo(context, true, true, true);
        joVar.setTextSize(bm.M(18.0f));
        joVar.setTypeface(bm.o());
        izb.U(joVar, i2, null);
        linearLayout.addView(joVar, l3f.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(joVar);
        t7 t7Var = new t7(context, null, gyb.v0(null, i3, false), gyb.v0(null, i2, false), false, null);
        t7Var.setIcon(R.drawable.msg_clear);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            ezb M2 = izb.M(i3);
            t7Var.setBackground(background);
            izb.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            izb.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(ki6.M0(2131751557, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: q81
            public final /* synthetic */ j91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                j91 j91Var = this.b;
                switch (b3) {
                    case 0:
                        j91Var.G.w();
                        break;
                    default:
                        j91Var.G.clear();
                        break;
                }
            }
        });
    }

    public final gg9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof i91 ? ((i91) view).a : (gg9) view;
    }

    public final void b(o81 o81Var, a91 a91Var) {
        gg9 listView = getListView();
        if (a91Var.e == 2) {
            if (!(listView.getAdapter() instanceof b91)) {
                return;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            e eVar = this.e;
            r0.T1(null, eVar, null);
            w81 w81Var = this.s;
            if (w81Var == null) {
                w81Var = new w81(this);
                this.s = w81Var;
            }
            w81Var.a = listView;
            File file = o81Var.a;
            File file2 = o81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new wu6(0, file2.getPath(), 0, o81Var.d == 1, 0, 0));
                PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
            } else {
                bm.v2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (a91Var.e == 3) {
            if (!MediaController.y().H(o81Var.f)) {
                MediaController.y().Q(o81Var.f);
            } else if (MediaController.y().G()) {
                MediaController.y().Q(o81Var.f);
            } else {
                MediaController.y().P(o81Var.f, true);
            }
        }
    }

    public final void c(c91 c91Var, e91 e91Var, gg9 gg9Var) {
        ArrayList arrayList = e91Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        w81 w81Var = this.s;
        if (w81Var == null) {
            w81Var = new w81(this);
            this.s = w81Var;
        }
        w81Var.a = gg9Var;
        if (arrayList.indexOf(c91Var) >= 0) {
            PhotoViewer.r0().o1(e91Var.r, arrayList.indexOf(c91Var), -1, false, this.s, null);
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
                h91[] h91VarArr = this.r;
                if (i >= h91VarArr.length) {
                    break;
                }
                h91 h91Var = h91VarArr[i];
                if (h91Var != null) {
                    if (h91Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(h91VarArr[i]);
                    } else if (h91VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(h91VarArr[i]);
                    } else if (h91VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(h91VarArr[i]);
                    } else if (h91VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(h91VarArr[i]);
                    } else if (h91VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(h91VarArr[i]);
                    } else if (h91VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(h91VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        htc htcVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) htcVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        kua kuaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((h91) arrayList.get(i2)).b == ((h91) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                u81 u81Var = ((h91) arrayList2.get(i3)).c;
                ((h91) arrayList2.get(i3)).c.F();
            }
            if (kuaVar == null) {
                kuaVar.s();
                return;
            }
            return;
        }
        htcVar.D(kuaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (kuaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            htc htcVar = this.n;
            if (i >= htcVar.getViewPages().length) {
                return;
            }
            gg9 a = a(htcVar.getViewPages()[i]);
            if (a != null) {
                bm.Y3(a);
            }
            i++;
        }
    }

    public gg9 getListView() {
        return a(this.n.getCurrentView());
    }

    public htc getViewPager() {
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

    public void setCacheModel(p81 p81Var) {
        this.h = p81Var;
        d();
    }

    public void setDelegate(y81 y81Var) {
        this.G = y81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // zxb
    public final void updateColors() {
        try {
            this.a.a(gyb.v0(null, gyb.s8, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
