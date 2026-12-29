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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class q91 extends FrameLayout implements rle, dt7 {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final hb I;
    public f91 J;
    public final ff0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final pjf d;
    public final e e;
    public final ArrayList f;
    public x81 h;
    public final qjf n;
    public final o91[] r;
    public e91 s;
    public int w;
    public final fua x;
    public int y;

    public q91(Context context, e eVar, d65 d65Var, fua fuaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        o91[] o91VarArr = new o91[5];
        this.r = o91VarArr;
        final byte b = 1;
        this.I = new hb(this, b);
        this.e = eVar;
        this.x = fuaVar;
        if (fuaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        o91VarArr[0] = new o91(fj6.M0(2131750719, null), 0, new g91(this));
        o91VarArr[1] = new o91(fj6.M0(2131748257, null), 1, new l91(this));
        o91VarArr[2] = new o91(fj6.M0(2131744937, null), 2, new i91(this));
        o91VarArr[3] = new o91(fj6.M0(2131747920, null), 3, new n91(this));
        int i = 0;
        while (true) {
            o91[] o91VarArr2 = this.r;
            if (i >= o91VarArr2.length) {
                break;
            }
            o91 o91Var = o91VarArr2[i];
            if (o91Var != null) {
                this.f.add(i, o91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        qjf qjfVar = fuaVar == null ? new qjf(getContext(), null) : new eh9(context, eVar.getResourceProvider(), fuaVar);
        this.n = qjfVar;
        qjfVar.setAllowDisallowInterceptTouch(false);
        if (d65Var != null) {
            d65Var.c(qjfVar);
        }
        addView(qjfVar, euh.d(-1, -1.0f, 48, 0.0f, (d65Var == null && fuaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        pjf l = qjfVar.l(d65Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, euh.c(48.0f, -1));
        if (d65Var != null) {
            frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        }
        addView(frameLayout, euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        qjfVar.setAdapter(new b91(this, context, d65Var, eVar, fuaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        ane.h(yle.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, euh.c(48.0f, -1));
        nm.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ff0 ff0Var = new ff0(true);
        this.a = ff0Var;
        imageView.setImageDrawable(ff0Var);
        int i2 = yle.s8;
        ff0Var.a(yle.v0(null, i2, false));
        int i3 = yle.t8;
        qw9 d0 = yle.d0(yle.v0(null, i3, false), 1, -1);
        wme M = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, null);
        imageView.setContentDescription(fj6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: y81
            public final /* synthetic */ q91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                q91 q91Var = this.b;
                switch (b3) {
                    case 0:
                        q91Var.J.M0();
                        break;
                    default:
                        q91Var.J.clear();
                        break;
                }
            }
        });
        vo voVar = new vo(context, true, true, true);
        voVar.setTextSize(nm.M(18.0f));
        voVar.setTypeface(nm.o());
        ane.U(voVar, i2, null);
        linearLayout.addView(voVar, euh.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(voVar);
        r7 r7Var = new r7(context, null, yle.v0(null, i3, false), yle.v0(null, i2, false), false, null);
        r7Var.setIcon(R.drawable.msg_clear);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            wme M2 = ane.M(i3);
            r7Var.setBackground(background);
            ane.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            ane.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(fj6.M0(2131751521, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: y81
            public final /* synthetic */ q91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                q91 q91Var = this.b;
                switch (b3) {
                    case 0:
                        q91Var.J.M0();
                        break;
                    default:
                        q91Var.J.clear();
                        break;
                }
            }
        });
    }

    public final ch9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof p91 ? ((p91) view).a : (ch9) view;
    }

    public final void b(w81 w81Var, h91 h91Var) {
        ch9 listView = getListView();
        if (h91Var.e == 2) {
            if (!(listView.getAdapter() instanceof i91)) {
                return;
            }
            PhotoViewer s0 = PhotoViewer.s0();
            e eVar = this.e;
            s0.U1(null, eVar, null);
            e91 e91Var = this.s;
            if (e91Var == null) {
                e91Var = new e91(this);
                this.s = e91Var;
            }
            e91Var.a = listView;
            File file = w81Var.a;
            File file2 = w81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new bw6(0, file2.getPath(), 0, w81Var.d == 1, 0, 0));
                PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
            } else {
                nm.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (h91Var.e == 3) {
            if (!MediaController.x().H(w81Var.f)) {
                MediaController.x().Q(w81Var.f);
            } else if (MediaController.x().G()) {
                MediaController.x().Q(w81Var.f);
            } else {
                MediaController.x().P(w81Var.f, true);
            }
        }
    }

    public final void c(j91 j91Var, l91 l91Var, ch9 ch9Var) {
        ArrayList arrayList = l91Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        e91 e91Var = this.s;
        if (e91Var == null) {
            e91Var = new e91(this);
            this.s = e91Var;
        }
        e91Var.a = ch9Var;
        if (arrayList.indexOf(j91Var) >= 0) {
            PhotoViewer.s0().p1(l91Var.r, arrayList.indexOf(j91Var), -1, false, this.s, null);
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
                o91[] o91VarArr = this.r;
                if (i >= o91VarArr.length) {
                    break;
                }
                o91 o91Var = o91VarArr[i];
                if (o91Var != null) {
                    if (o91Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(o91VarArr[i]);
                    } else if (o91VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(o91VarArr[i]);
                    } else if (o91VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(o91VarArr[i]);
                    } else if (o91VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(o91VarArr[i]);
                    } else if (o91VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(o91VarArr[i]);
                    } else if (o91VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(o91VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        qjf qjfVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) qjfVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        fua fuaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((o91) arrayList.get(i2)).b == ((o91) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                c91 c91Var = ((o91) arrayList2.get(i3)).c;
                ((o91) arrayList2.get(i3)).c.F();
            }
            if (fuaVar == null) {
                fuaVar.s();
                return;
            }
            return;
        }
        qjfVar.D(fuaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (fuaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            qjf qjfVar = this.n;
            if (i >= qjfVar.getViewPages().length) {
                return;
            }
            ch9 a = a(qjfVar.getViewPages()[i]);
            if (a != null) {
                nm.a4(a);
            }
            i++;
        }
    }

    public ch9 getListView() {
        return a(this.n.getCurrentView());
    }

    public qjf getViewPager() {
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

    public void setCacheModel(x81 x81Var) {
        this.h = x81Var;
        d();
    }

    public void setDelegate(f91 f91Var) {
        this.J = f91Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.a.a(yle.v0(null, yle.s8, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
