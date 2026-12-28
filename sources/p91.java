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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class p91 extends FrameLayout implements tie, yr7 {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final hb I;
    public e91 J;
    public final ff0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final sff d;
    public final e e;
    public final ArrayList f;
    public w81 h;
    public final tff n;
    public final n91[] r;
    public d91 s;
    public int w;
    public final msa x;
    public int y;

    public p91(Context context, e eVar, c65 c65Var, msa msaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        n91[] n91VarArr = new n91[5];
        this.r = n91VarArr;
        final byte b = 1;
        this.I = new hb(this, b);
        this.e = eVar;
        this.x = msaVar;
        if (msaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        n91VarArr[0] = new n91(ki6.M0(2131750719, null), 0, new f91(this));
        n91VarArr[1] = new n91(ki6.M0(2131748290, null), 1, new k91(this));
        n91VarArr[2] = new n91(ki6.M0(2131744970, null), 2, new h91(this));
        n91VarArr[3] = new n91(ki6.M0(2131747953, null), 3, new m91(this));
        int i = 0;
        while (true) {
            n91[] n91VarArr2 = this.r;
            if (i >= n91VarArr2.length) {
                break;
            }
            n91 n91Var = n91VarArr2[i];
            if (n91Var != null) {
                this.f.add(i, n91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        tff tffVar = msaVar == null ? new tff(getContext(), null) : new mf9(context, eVar.getResourceProvider(), msaVar);
        this.n = tffVar;
        tffVar.setAllowDisallowInterceptTouch(false);
        if (c65Var != null) {
            c65Var.c(tffVar);
        }
        addView(tffVar, nqh.d(-1, -1.0f, 48, 0.0f, (c65Var == null && msaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        sff l = tffVar.l(c65Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, nqh.c(48.0f, -1));
        if (c65Var != null) {
            frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        }
        addView(frameLayout, nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        tffVar.setAdapter(new a91(this, context, c65Var, eVar, msaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        cke.h(aje.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, nqh.c(48.0f, -1));
        nm.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ff0 ff0Var = new ff0(true);
        this.a = ff0Var;
        imageView.setImageDrawable(ff0Var);
        int i2 = aje.s8;
        ff0Var.a(aje.v0(null, i2, false));
        int i3 = aje.t8;
        wu9 d0 = aje.d0(aje.v0(null, i3, false), 1, -1);
        yje M = cke.M(i3);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, null);
        imageView.setContentDescription(ki6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: x81
            public final /* synthetic */ p91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                p91 p91Var = this.b;
                switch (b3) {
                    case 0:
                        p91Var.J.M0();
                        break;
                    default:
                        p91Var.J.clear();
                        break;
                }
            }
        });
        vo voVar = new vo(context, true, true, true);
        voVar.setTextSize(nm.M(18.0f));
        voVar.setTypeface(nm.o());
        cke.U(voVar, i2, null);
        linearLayout.addView(voVar, nqh.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(voVar);
        r7 r7Var = new r7(context, null, aje.v0(null, i3, false), aje.v0(null, i2, false), false, null);
        r7Var.setIcon(R.drawable.msg_clear);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            yje M2 = cke.M(i3);
            r7Var.setBackground(background);
            cke.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            cke.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(ki6.M0(2131751521, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: x81
            public final /* synthetic */ p91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                p91 p91Var = this.b;
                switch (b3) {
                    case 0:
                        p91Var.J.M0();
                        break;
                    default:
                        p91Var.J.clear();
                        break;
                }
            }
        });
    }

    public final kf9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof o91 ? ((o91) view).a : (kf9) view;
    }

    public final void b(v81 v81Var, g91 g91Var) {
        kf9 listView = getListView();
        if (g91Var.e == 2) {
            if (!(listView.getAdapter() instanceof h91)) {
                return;
            }
            PhotoViewer s0 = PhotoViewer.s0();
            e eVar = this.e;
            s0.U1(null, eVar, null);
            d91 d91Var = this.s;
            if (d91Var == null) {
                d91Var = new d91(this);
                this.s = d91Var;
            }
            d91Var.a = listView;
            File file = v81Var.a;
            File file2 = v81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new uu6(0, file2.getPath(), 0, v81Var.d == 1, 0, 0));
                PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
            } else {
                nm.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (g91Var.e == 3) {
            if (!MediaController.x().H(v81Var.f)) {
                MediaController.x().Q(v81Var.f);
            } else if (MediaController.x().G()) {
                MediaController.x().Q(v81Var.f);
            } else {
                MediaController.x().P(v81Var.f, true);
            }
        }
    }

    public final void c(i91 i91Var, k91 k91Var, kf9 kf9Var) {
        ArrayList arrayList = k91Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        d91 d91Var = this.s;
        if (d91Var == null) {
            d91Var = new d91(this);
            this.s = d91Var;
        }
        d91Var.a = kf9Var;
        if (arrayList.indexOf(i91Var) >= 0) {
            PhotoViewer.s0().p1(k91Var.r, arrayList.indexOf(i91Var), -1, false, this.s, null);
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
                n91[] n91VarArr = this.r;
                if (i >= n91VarArr.length) {
                    break;
                }
                n91 n91Var = n91VarArr[i];
                if (n91Var != null) {
                    if (n91Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(n91VarArr[i]);
                    } else if (n91VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(n91VarArr[i]);
                    } else if (n91VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(n91VarArr[i]);
                    } else if (n91VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(n91VarArr[i]);
                    } else if (n91VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(n91VarArr[i]);
                    } else if (n91VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(n91VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        tff tffVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) tffVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        msa msaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((n91) arrayList.get(i2)).b == ((n91) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                b91 b91Var = ((n91) arrayList2.get(i3)).c;
                ((n91) arrayList2.get(i3)).c.F();
            }
            if (msaVar == null) {
                msaVar.s();
                return;
            }
            return;
        }
        tffVar.D(msaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (msaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            tff tffVar = this.n;
            if (i >= tffVar.getViewPages().length) {
                return;
            }
            kf9 a = a(tffVar.getViewPages()[i]);
            if (a != null) {
                nm.a4(a);
            }
            i++;
        }
    }

    public kf9 getListView() {
        return a(this.n.getCurrentView());
    }

    public tff getViewPager() {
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

    public void setCacheModel(w81 w81Var) {
        this.h = w81Var;
        d();
    }

    public void setDelegate(e91 e91Var) {
        this.J = e91Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.a.a(aje.v0(null, aje.s8, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
