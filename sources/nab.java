// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class nab extends ky0 implements as7 {
    public a66 A1;
    public final e B1;
    public xr0 C1;
    public final Activity D1;
    public int E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public TLRPC.TL_messages_stickerSet I1;
    public TLRPC.Document J1;
    public wca K1;
    public TLRPC.InputStickerSet L1;
    public ArrayList M1;
    public final ArrayList N1;
    public ArrayList O1;
    public HashMap P1;
    public final String Q1;
    public final kab R1;
    public lab S1;
    public ch5 T1;
    public int U1;
    public int V1;
    public boolean W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public int a2;
    public final qp b2;
    public final cab c2;
    public jya d2;
    public String e2;
    public int f2;
    public boolean g2;
    public Pattern h1;
    public String h2;
    public s1a i1;
    public Runnable i2;
    public jab j1;
    public ArrayList j2;
    public iy5 k1;
    public int k2;
    public TLRPC.Document l1;
    public int l2;
    public na6 m1;
    public r7 n1;
    public a8 o1;
    public un p1;
    public up8 q1;
    public FrameLayout r1;
    public FrameLayout s1;
    public TextView t1;
    public View u1;
    public af0 v1;
    public TextView w1;
    public d99 x1;
    public final AnimatorSet[] y1;
    public final View[] z1;

    public nab(Context context, Object obj, TLObject tLObject, stb stbVar) {
        super(1, stbVar, context, false);
        this.y1 = new AnimatorSet[2];
        this.z1 = new View[2];
        this.Z1 = true;
        this.b2 = new qp((byte) 8);
        this.c2 = new cab(this);
        this.H0 = stbVar;
        F();
        this.D1 = (Activity) context;
        TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = new TLRPC.TL_messages_getAttachedStickers();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            TLRPC.TL_inputStickeredMediaPhoto tL_inputStickeredMediaPhoto = new TLRPC.TL_inputStickeredMediaPhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_inputStickeredMediaPhoto.id = tL_inputPhoto;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            tL_inputPhoto.file_reference = bArr;
            if (bArr == null) {
                tL_inputPhoto.file_reference = new byte[0];
            }
            tL_messages_getAttachedStickers.media = tL_inputStickeredMediaPhoto;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.TL_inputStickeredMediaDocument tL_inputStickeredMediaDocument = new TLRPC.TL_inputStickeredMediaDocument();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputStickeredMediaDocument.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            tL_inputDocument.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            tL_messages_getAttachedStickers.media = tL_inputStickeredMediaDocument;
        }
        hg8 hg8Var = (hg8) this;
        this.V1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getAttachedStickers, new yu0((Object) hg8Var, obj, (Object) tL_messages_getAttachedStickers, (Object) new zxa(hg8Var, tL_messages_getAttachedStickers, (byte) 7), (byte) 24));
        E0(context);
    }

    public static void B0(e eVar, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, TLRPC.Document document) {
        TLRPC.StickerSet stickerSet;
        if (eVar != null) {
            bw1 bw1Var = eVar instanceof bw1 ? (bw1) eVar : null;
            boolean z = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.creator) ? false : true;
            if (document == null || !document.mime_type.equals("image/webp")) {
                ol.e3(new ze7(eVar, (Object) tL_messages_stickerSet, (Object) document, (Object) bw1Var, z, (byte) 21), 300L);
                return;
            }
            ArrayList arrayList = new ArrayList();
            qe4.H(ygc.t0);
            File L = qe4.L(document, null, true, true);
            if (L == null || !L.exists()) {
                return;
            }
            ol.e3(new oba(L, arrayList, eVar, bw1Var, document, z, tL_messages_stickerSet), 300L);
        }
    }

    public final void A0() {
        if (this.H1) {
            this.k1.h(null);
            this.H1 = false;
            this.b2.p(true);
            ol.e0(this.i1, new ym0((byte) 28));
            this.n1.postDelayed(new z9b(this, (byte) 0), 200L);
            this.p1.c(pf6.M0(2131751178, null), true, true);
        }
    }

    public final void C0() {
        if (this.H1) {
            return;
        }
        this.k1.h(this.i1);
        byte b = 1;
        this.H1 = true;
        qp qpVar = this.b2;
        boolean z = false;
        qpVar.p(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) qpVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) qpVar.e).add(valueOf);
                ((ArrayList) qpVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = (long) (Utilities.b.nextFloat() * 300.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new mab(qpVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = ol.M(0.5f);
            boolean z2 = z;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[z2 ? 1 : 0] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new mab(qpVar, i2, (byte) 4));
            ofFloat2.setRepeatCount(-1);
            ofFloat2.setRepeatMode(1);
            ofFloat2.setInterpolator(new LinearInterpolator());
            ofFloat2.setCurrentPlayTime(nextFloat);
            ofFloat2.setDuration(360L);
            ofFloat2.start();
            float[] fArr2 = new float[4];
            fArr2[z2 ? 1 : 0] = f2;
            fArr2[1] = M;
            fArr2[2] = f2 - M;
            fArr2[3] = f2;
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
            ofFloat3.addUpdateListener(new mab(qpVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) qpVar.a).add(ofFloat);
            ((ArrayList) qpVar.b).add(ofFloat2);
            ((ArrayList) qpVar.c).add(ofFloat3);
            i2++;
            z = z2 ? 1 : 0;
            f = f2;
        }
        ol.e0(this.i1, new ym0((byte) 29));
        this.n1.postDelayed(new z9b(this, b), 200L);
        this.p1.c(pf6.M0(2131751311, null), true, true);
    }

    public final void D0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new rb9((Object) this, (byte) 24));
        animatorSet.start();
    }

    public final void E0(Context context) {
        fab fabVar = new fab(this, context);
        this.b = fabVar;
        fabVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i = this.s0;
        viewGroup.setPadding(i, 0, i, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 51);
        layoutParams.topMargin = ol.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.z1;
        viewArr[0] = view;
        int i2 = xtb.V5;
        vub.h(i2, this.H0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        byte b = 1;
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        s1a s1aVar = new s1a((byte) 5, context, this);
        this.i1 = s1aVar;
        s1aVar.setTag(14);
        s1a s1aVar2 = this.i1;
        getContext();
        xr0 xr0Var = new xr0(this);
        this.C1 = xr0Var;
        s1aVar2.setLayoutManager(xr0Var);
        this.C1.O = new as1(this, (byte) 18);
        this.k1 = new iy5(new gab(this));
        s1a s1aVar3 = this.i1;
        jab jabVar = new jab(this, context);
        this.j1 = jabVar;
        s1aVar3.setAdapter(jabVar);
        this.i1.setVerticalScrollBarEnabled(false);
        this.i1.i(new bs1((byte) 14));
        this.i1.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        this.i1.setClipToPadding(false);
        this.i1.setEnabled(true);
        vub.H(this.i1, xtb.A5, this.H0);
        this.i1.setOnTouchListener(new a7(this, (byte) 16));
        this.i1.setOnScrollListener(new q6b(this, b));
        d99 d99Var = new d99(this, (byte) 17);
        this.x1 = d99Var;
        this.i1.setOnItemClickListener(d99Var);
        this.b.addView(this.i1, tye.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        a66 a66Var = new a66((byte) 29, context, this);
        this.A1 = a66Var;
        this.b.addView(a66Var, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.i1.setEmptyView(this.A1);
        this.A1.setOnTouchListener(new d12((byte) 26));
        na6 na6Var = new na6(context, null);
        this.m1 = na6Var;
        na6Var.setLines(1);
        this.m1.setSingleLine(true);
        vub.X(this.m1, xtb.j5, this.H0);
        this.m1.setTextSize(1, 20.0f);
        vub.G(this.m1, xtb.k5, this.H0);
        this.m1.setEllipsize(TextUtils.TruncateAt.END);
        this.m1.setPadding(ol.M(18.0f), ol.M(6.0f), ol.M(18.0f), ol.M(6.0f));
        this.m1.setGravity(16);
        this.m1.setTypeface(ol.o());
        this.b.addView(this.m1, tye.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        r7 r7Var = new r7(context, null, 0, xtb.v0(xtb.Aj, this.H0), false, this.H0);
        this.n1 = r7Var;
        r7Var.setLongClickEnabled(false);
        this.n1.setSubMenuOpenSide(2);
        this.n1.setIcon(R.drawable.ic_ab_other);
        r7 r7Var2 = this.n1;
        int i3 = xtb.Ej;
        vub.R(r7Var2, xtb.f0(xtb.v0(i3, this.H0), 1, -1), null, vub.M(i3), this.H0);
        this.b.addView(this.n1, tye.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.n1.e(1, R.drawable.msg_share, pf6.M0(2131744489, null));
        this.n1.e(2, R.drawable.msg_link, pf6.M0(2131751719, null));
        this.n1.setOnClickListener(new x9b(this, b));
        this.n1.setDelegate(new y9b(this));
        this.n1.setContentDescription(pf6.M0(2131754834, null));
        this.n1.setVisibility(this.L1 != null ? 0 : 8);
        this.A1.addView(new RadialProgressView(context, null), tye.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, ol.f1(), 83);
        layoutParams2.bottomMargin = ol.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        vub.h(i2, this.H0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        un unVar = new un(context, false, false, false);
        this.p1 = unVar;
        int i4 = xtb.h5;
        int v0 = xtb.v0(i4, this.H0);
        int i5 = xtb.i6;
        eg0 g0 = xtb.g0(v0, xtb.v0(i5, this.H0));
        rub M = vub.M(i4);
        rub M2 = vub.M(i5);
        stb stbVar = this.H0;
        unVar.setBackground(g0);
        vub.j(unVar, g0, M, M2, stbVar);
        un unVar2 = this.p1;
        int i6 = xtb.n5;
        this.a2 = i6;
        vub.U(unVar2, i6, this.H0);
        this.p1.setTextSize(ol.M(14.0f));
        this.p1.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        this.p1.setTypeface(ol.o());
        this.p1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r1 = frameLayout;
        frameLayout.addView(this.p1, tye.c(48.0f, -1));
        this.b.addView(this.r1, tye.e(-1, -2, 83));
        up8 up8Var = new up8(ol.M(24.0f), this.H0, context, false);
        this.q1 = up8Var;
        up8Var.setIcon(R.raw.unlock_icon);
        this.q1.setVisibility(4);
        this.b.addView(this.q1, tye.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.s1.setSoundEffectsEnabled(false);
        this.b.addView(this.s1, tye.c(-1.0f, -1));
        this.s1.setOnClickListener(new x9b(this, (byte) 2));
        af0 af0Var = new af0(context);
        this.v1 = af0Var;
        af0Var.setAspectFit(true);
        this.v1.setLayerNum(7);
        this.s1.addView(this.v1);
        TextView textView = new TextView(context);
        this.w1 = textView;
        textView.setTextSize(1, 30.0f);
        this.w1.setGravity(85);
        this.s1.addView(this.w1);
        TextView textView2 = new TextView(context);
        this.t1 = textView2;
        textView2.setTextSize(1, 14.0f);
        vub.X(this.t1, i6, this.H0);
        vub.R(this.t1, xtb.g0(xtb.v0(i4, this.H0), xtb.v0(i5, this.H0)), vub.M(i4), vub.M(i5), this.H0);
        this.t1.setGravity(17);
        this.t1.setPadding(ol.M(29.0f), 0, ol.M(29.0f), 0);
        this.t1.setTypeface(ol.o());
        this.s1.addView(this.t1, tye.e(-1, 48, 83));
        this.t1.setOnClickListener(new x9b(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, ol.f1(), 83);
        layoutParams3.bottomMargin = ol.M(48.0f);
        View view3 = new View(context);
        this.u1 = view3;
        vub.h(i2, this.H0, view3);
        this.s1.addView(this.u1, layoutParams3);
        es7.e().b(this, es7.l4);
        if (this.N1 != null) {
            es7.f(this.a).b(this, es7.U1);
            es7.f(this.a).b(this, es7.V1);
        }
        es7.f(this.a).b(this, es7.x0);
        O0();
        Q0();
        N0();
        M0(false);
        this.j1.f();
    }

    public final boolean F0() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.I1;
        if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis) {
            return tL_messages_stickerSet == null && this.G1;
        }
        return true;
    }

    public final void G0() {
        String str;
        if (this.L1 != null) {
            hw6 d0 = hw6.d0(this.a);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.I1;
            if (tL_messages_stickerSet == null && (str = this.L1.short_name) != null) {
                tL_messages_stickerSet = d0.q0(str);
                this.I1 = tL_messages_stickerSet;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
            if (tL_messages_stickerSet == null) {
                tL_messages_stickerSet2 = d0.p0(this.L1.id);
                this.I1 = tL_messages_stickerSet2;
            }
            if (tL_messages_stickerSet2 == null) {
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                tL_messages_getStickerSet.stickerset = this.L1;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getStickerSet, new zxa(this, d0, (byte) 6));
            } else {
                if (this.j1 != null) {
                    Q0();
                    O0();
                    this.j1.f();
                }
                N0();
                d0.s1(this.I1);
                y0();
            }
        }
        if (this.I1 != null) {
            this.X1 = !r0.set.masks;
        }
        y0();
    }

    public final void H0(wca wcaVar) {
        int indexOf = this.O1.indexOf(wcaVar);
        if (indexOf >= 0) {
            this.O1.remove(indexOf);
            this.j1.s(indexOf);
            if (this.O1.isEmpty()) {
                dismiss();
            } else {
                O0();
            }
        }
    }

    public final void I0(int i, boolean z) {
        if (this.M1 == null) {
            View[] viewArr = this.z1;
            if (z) {
                if (viewArr[i].getTag() == null) {
                    return;
                }
            } else if (viewArr[i].getTag() != null) {
                return;
            }
            viewArr[i].setTag(z ? null : 1);
            if (z) {
                viewArr[i].setVisibility(0);
            }
            AnimatorSet[] animatorSetArr = this.y1;
            AnimatorSet animatorSet = animatorSetArr[i];
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[i] = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[i], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            animatorSetArr[i].setDuration(150L);
            animatorSetArr[i].addListener(new y5(this, i, z));
            animatorSetArr[i].start();
        }
    }

    public final void J0(View.OnClickListener onClickListener, String str, int i) {
        K0(onClickListener, str, i, -1, -1);
    }

    public final void K0(View.OnClickListener onClickListener, String str, int i, int i2, int i3) {
        if (i >= 0) {
            un unVar = this.p1;
            this.a2 = i;
            vub.U(unVar, i, this.H0);
        }
        this.p1.c(str, false, true);
        this.p1.setOnClickListener(onClickListener);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.z1[1].getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.i1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.A1.getLayoutParams();
        if (onClickListener == null) {
            this.p1.setAlpha(0.0f);
        } else if (i2 < 0 || i3 < 0) {
            un unVar2 = this.p1;
            int i4 = xtb.h5;
            int v0 = xtb.v0(i4, this.H0);
            int i5 = xtb.q7;
            vub.R(unVar2, xtb.g0(v0, xtb.p1(0.1f, xtb.v0(i5, this.H0))), vub.M(i4), vub.K(0.1f, i5), this.H0);
            this.r1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M = ol.M(48.0f);
            marginLayoutParams2.bottomMargin = M;
            marginLayoutParams3.bottomMargin = M;
            marginLayoutParams4.bottomMargin = M;
            if (this.p1.getAlpha() < 1.0f) {
                op8.t(this.p1.animate().alpha(1.0f), j63.h, 240L);
            }
        } else {
            un unVar3 = this.p1;
            int M2 = ol.M(24.0f);
            int v02 = xtb.v0(i2, this.H0);
            int v03 = xtb.v0(i3, this.H0);
            vub.R(unVar3, xtb.i0(M2, M2, M2, M2, v02, v03, v03), vub.M(i2), vub.M(i3), this.H0);
            vub.h(xtb.h5, this.H0, this.r1);
            int M3 = ol.M(8.0f);
            marginLayoutParams.bottomMargin = M3;
            marginLayoutParams.rightMargin = M3;
            marginLayoutParams.topMargin = M3;
            marginLayoutParams.leftMargin = M3;
            int M4 = ol.M(64.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.p1.getAlpha() < 1.0f) {
                op8.t(this.p1.animate().alpha(1.0f), j63.h, 240L);
            }
        }
        this.b.requestLayout();
    }

    public final void L0(int i) {
        this.U1 = i;
        if (this.M1 == null) {
            float f = i;
            this.m1.setTranslationY(f);
            if (this.N1 == null) {
                this.n1.setTranslationY(f);
            }
            this.z1[0].setTranslationY(f);
        }
        this.b.invalidate();
    }

    public final void M0(boolean z) {
        this.j1.getClass();
        this.m1.setHighlightColor(xtb.v0(xtb.l5, this.H0));
        this.s1.setBackgroundColor(xtb.v0(xtb.h5, this.H0) & (-536870913));
        this.n1.setIconColor(xtb.v0(xtb.Aj, this.H0));
        this.n1.O(xtb.v0(xtb.E8, this.H0), false);
        this.n1.O(xtb.v0(xtb.F8, this.H0), true);
        this.n1.setPopupItemsSelectorColor(xtb.v0(xtb.I5, this.H0));
        this.n1.I(xtb.v0(xtb.G8, this.H0));
        if (this.o1 != null) {
            int v0 = xtb.v0(xtb.q7, this.H0);
            this.o1.d(v0, v0);
            this.o1.setSelectorColor(xtb.p1(0.1f, v0));
            if (this.o1.getRightIcon() != null && v0 != this.k2) {
                this.k2 = v0;
                this.o1.getRightIcon().setColorFilter(v0);
            }
        }
        if (z) {
            if (xtb.f1() && this.j2 == null) {
                ArrayList P = P();
                this.j2 = P;
                int size = P.size();
                for (int i = 0; i < size; i++) {
                    ((xub) this.j2.get(i)).g = null;
                }
            }
            int size2 = this.j2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                xub xubVar = (xub) this.j2.get(i2);
                xubVar.e(xtb.v0(xubVar.e, this.H0), false, false);
            }
        }
        if (xtb.f1() || this.j2 == null) {
            return;
        }
        this.j2 = null;
    }

    public final void N0() {
        if (this.b == null || ygc.h(this.a).p()) {
            return;
        }
        t87.U3(this.I1);
    }

    public final void O0() {
        ArrayList<TLRPC.Document> arrayList;
        boolean z;
        TLRPC.StickerSet stickerSet;
        String G;
        String G2;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet2;
        TLRPC.StickerSet stickerSet3;
        TLRPC.StickerSet stickerSet4;
        TLRPC.StickerSet stickerSet5;
        TLRPC.StickerSet stickerSet6;
        boolean z2;
        TLRPC.StickerSet stickerSet7;
        if (this.m1 == null) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.I1;
        int i = 1;
        byte b = 0;
        if (tL_messages_stickerSet == null || (arrayList = tL_messages_stickerSet.documents) == null || arrayList.isEmpty()) {
            ArrayList arrayList3 = this.N1;
            if (arrayList3 == null) {
                J0(new x9b(this, b), pf6.M0(2131751998, null), xtb.n5);
                return;
            }
            na6 na6Var = this.m1;
            ArrayList arrayList4 = this.O1;
            na6Var.setText(pf6.G(arrayList4 != null ? arrayList4.size() : arrayList3.size(), "Stickers", new Object[0]));
            HashMap hashMap = this.P1;
            if (hashMap != null && !hashMap.isEmpty()) {
                J0(null, pf6.M0(2131748975, null), xtb.q5);
                this.p1.setEnabled(false);
                return;
            } else {
                x9b x9bVar = new x9b(this, (byte) 14);
                ArrayList arrayList5 = this.O1;
                J0(x9bVar, pf6.a0("ImportStickers", null, 2131748988, pf6.G(arrayList5 != null ? arrayList5.size() : arrayList3.size(), "Stickers", new Object[0])), xtb.n5);
                this.p1.setEnabled(true);
                return;
            }
        }
        CharSequence m = sx3.m(this.I1.set.title, this.m1.getPaint().getFontMetricsInt(), false, null, 0);
        byte b2 = 4;
        try {
            Pattern pattern = this.h1;
            if (pattern == null) {
                pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                this.h1 = pattern;
            }
            Matcher matcher = pattern.matcher(m);
            SpannableStringBuilder spannableStringBuilder = null;
            while (matcher.find()) {
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder(m);
                }
                int start = matcher.start();
                int end = matcher.end();
                if (this.I1.set.title.charAt(start) != '@') {
                    start++;
                }
                spannableStringBuilder.setSpan(new cj(this, m.subSequence(start + 1, end).toString(), b2), start, end, 0);
            }
            if (spannableStringBuilder != null) {
                m = spannableStringBuilder;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        this.m1.setText(m);
        if (F0()) {
            int measuredWidth = this.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ol.q.x;
            }
            this.j1.d = Math.max(1, measuredWidth / ol.M(ol.P1() ? 60.0f : 45.0f));
        } else {
            this.j1.d = 5;
        }
        this.C1.x1(this.j1.d);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.I1;
        if (tL_messages_stickerSet2 == null || (stickerSet7 = tL_messages_stickerSet2.set) == null || !stickerSet7.emojis || ygc.h(this.a).p() || this.T1 != null) {
            this.q1.setVisibility(4);
        } else if (this.I1.documents != null) {
            for (int i2 = 0; i2 < this.I1.documents.size(); i2++) {
                if (!t87.m3(this.I1.documents.get(i2))) {
                    this.q1.setVisibility(0);
                    this.p1.setBackground(null);
                    J0(null, null, -1);
                    this.q1.b(pf6.M0(2131743506, null), new x9b(this, (byte) 8), false);
                    return;
                }
            }
        }
        hw6 d0 = hw6.d0(this.a);
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.I1;
        if (tL_messages_stickerSet3 == null || (stickerSet6 = tL_messages_stickerSet3.set) == null || !stickerSet6.emojis) {
            z = tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !d0.D0(stickerSet.id, true);
        } else {
            ArrayList t0 = d0.t0(5);
            for (int i3 = 0; t0 != null && i3 < t0.size(); i3++) {
                if (t0.get(i3) != null && ((TLRPC.TL_messages_stickerSet) t0.get(i3)).set != null && ((TLRPC.TL_messages_stickerSet) t0.get(i3)).set.id == this.I1.set.id) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
            z = !z2;
        }
        ch5 ch5Var = this.T1;
        if (ch5Var != null) {
            x9b x9bVar2 = new x9b(this, (byte) 9);
            boolean z3 = ch5Var.c.O;
            boolean z4 = ch5Var.a;
            String M0 = z3 ? pf6.M0(z4 ? 2131746024 : 2131745259, null) : pf6.M0(z4 ? 2131746023 : 2131745258, null);
            boolean z5 = this.T1.a;
            K0(x9bVar2, M0, z5 ? xtb.q7 : xtb.Ji, !z5 ? xtb.Fi : -1, z5 ? -1 : xtb.Hi);
            return;
        }
        if (z) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = this.I1;
            if (tL_messages_stickerSet4 != null && (stickerSet5 = tL_messages_stickerSet4.set) != null && stickerSet5.emojis) {
                i = 5;
            } else if (tL_messages_stickerSet4 == null || (stickerSet4 = tL_messages_stickerSet4.set) == null || !stickerSet4.masks) {
                i = 0;
            }
            if (!d0.X[i]) {
                d0.D(i);
                K0(null, "", -1, -1, -1);
                return;
            }
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = this.I1;
        if (z) {
            if (tL_messages_stickerSet5 != null && (stickerSet3 = tL_messages_stickerSet5.set) != null && stickerSet3.masks) {
                ArrayList<TLRPC.Document> arrayList6 = tL_messages_stickerSet5.documents;
                G2 = pf6.G(arrayList6 == null ? 0 : arrayList6.size(), "AddManyMasksCount", new Object[0]);
            } else if (tL_messages_stickerSet5 == null || (stickerSet2 = tL_messages_stickerSet5.set) == null || !stickerSet2.emojis) {
                G2 = pf6.G((tL_messages_stickerSet5 == null || (arrayList2 = tL_messages_stickerSet5.documents) == null) ? 0 : arrayList2.size(), "AddManyStickersCount", new Object[0]);
            } else {
                ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet5.documents;
                G2 = pf6.G(arrayList7 == null ? 0 : arrayList7.size(), "AddManyEmojiCount", new Object[0]);
            }
            K0(new x9b(this, (byte) 10), G2, xtb.Ji, xtb.Fi, xtb.Hi);
        } else {
            TLRPC.StickerSet stickerSet8 = tL_messages_stickerSet5.set;
            boolean z6 = stickerSet8.creator;
            if (z6) {
                G = pf6.M0(this.H1 ? 2131751311 : 2131751178, null);
            } else if (stickerSet8.masks) {
                G = pf6.G(tL_messages_stickerSet5.documents.size(), "RemoveManyMasksCount", new Object[0]);
            } else {
                boolean z7 = stickerSet8.emojis;
                ArrayList<TLRPC.Document> arrayList8 = tL_messages_stickerSet5.documents;
                G = z7 ? pf6.G(arrayList8.size(), "RemoveManyEmojiCount", new Object[0]) : pf6.G(arrayList8.size(), "RemoveManyStickersCount", new Object[0]);
            }
            String str = G;
            if (z6) {
                K0(new x9b(this, (byte) 11), str, xtb.Ji, xtb.Fi, xtb.Hi);
            } else if (this.I1.set.official) {
                J0(new x9b(this, (byte) 12), str, xtb.q7);
            } else {
                J0(new x9b(this, (byte) 13), str, xtb.q7);
            }
        }
        this.j1.f();
    }

    @Override // ky0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        r10 r10Var = new r10(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.q0};
        int i = xtb.h5;
        arrayList.add(new xub(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (wub) null, i));
        arrayList.add(new xub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.zj));
        if (this.j1.r.M1 != null) {
            ib4.a(arrayList, r10Var);
        }
        arrayList.add(new xub(this.n1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ej));
        arrayList.add(new xub(this.p1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        un unVar = this.p1;
        int i2 = xtb.i6;
        arrayList.add(new xub(unVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.p1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.a2));
        arrayList.add(new xub(this.t1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.t1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        return arrayList;
    }

    public final void P0() {
        if (this.i1.getChildCount() <= 0) {
            L0(this.i1.getPaddingTop());
            return;
        }
        int i = 0;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.i1.getChildCount(); i3++) {
            View childAt = this.i1.getChildAt(i3);
            this.i1.getClass();
            int S = RecyclerView.S(childAt);
            if (i2 == -1 || i2 > S) {
                view = childAt;
                i2 = S;
            }
        }
        if (view == null || view.getTop() < 0) {
            I0(0, true);
        } else {
            int top = view.getTop();
            I0(0, false);
            i = top;
        }
        I0(1, true);
        if (this.U1 != i) {
            L0(i);
        }
    }

    public final void Q0() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        Point point = ol.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / ol.p);
        if (this.N1 != null) {
            this.t1.setText(pf6.M0(2131748974, null));
            vub.X(this.t1, xtb.q7, this.H0);
            float f = min;
            this.v1.setLayoutParams(tye.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setLayoutParams(tye.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.t1.setVisibility(0);
            this.u1.setVisibility(0);
            return;
        }
        if (this.R1 == null || ((tL_messages_stickerSet = this.I1) != null && tL_messages_stickerSet.set.masks)) {
            this.t1.setText(pf6.M0(2131751998, null));
            this.v1.setLayoutParams(tye.e(min, min, 17));
            this.w1.setLayoutParams(tye.e(min, min, 17));
            this.t1.setVisibility(8);
            this.u1.setVisibility(8);
            return;
        }
        this.t1.setText(pf6.M0(2131745304, null));
        float f2 = min;
        this.v1.setLayoutParams(tye.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.w1.setLayoutParams(tye.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.t1.setVisibility(0);
        this.u1.setVisibility(0);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            s1a s1aVar = this.i1;
            if (s1aVar != null) {
                int childCount = s1aVar.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.i1.getChildAt(i3).invalidate();
                }
                return;
            }
            return;
        }
        if (i == es7.U1) {
            HashMap hashMap = this.P1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                wca wcaVar = (wca) hashMap.get(str);
                if (wcaVar != null) {
                    wcaVar.a(this.a, (TLRPC.InputFile) objArr[1], new jya((Object) this, (Object) str, (Object) wcaVar, (byte) 10));
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.V1) {
            HashMap hashMap2 = this.P1;
            if (hashMap2 != null) {
                wca wcaVar2 = (wca) hashMap2.remove((String) objArr[0]);
                if (wcaVar2 != null) {
                    H0(wcaVar2);
                }
                if (this.P1.isEmpty()) {
                    O0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.x0) {
            if (this.L1 != null) {
                hw6 d0 = hw6.d0(this.a);
                String str2 = this.L1.short_name;
                r5 = str2 != null ? d0.q0(str2) : null;
                if (r5 == null) {
                    r5 = d0.p0(this.L1.id);
                }
            }
            if (r5 != null && r5 != this.I1) {
                this.I1 = r5;
                G0();
            }
            O0();
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public void dismiss() {
        super.dismiss();
        this.b2.p(false);
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.V1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V1, true);
            this.V1 = 0;
        }
        es7.e().n(this, es7.l4);
        if (this.N1 != null) {
            ArrayList arrayList = this.O1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    wca wcaVar = (wca) this.O1.get(i);
                    if (!wcaVar.c) {
                        qe4.H(this.a).b(wcaVar.a, false);
                    }
                    if (wcaVar.e) {
                        new File(wcaVar.a).delete();
                    }
                }
            }
            es7.f(this.a).n(this, es7.U1);
            es7.f(this.a).n(this, es7.V1);
        }
        es7.f(this.a).n(this, es7.x0);
        es7.e().k(es7.k1, 4);
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        M0(false);
        try {
            int v0 = xtb.v0(xtb.h5, this.H0);
            if (this.q0 != null && v0 != this.l2) {
                this.l2 = v0;
                o0(v0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ky0, xg0
    public final void n(Runnable runnable) {
        this.i2 = runnable;
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        if (oy2.e().E) {
            oy2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // ky0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        t31.a((FrameLayout) this.b, new sy(this, (byte) 20));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        t31.h((FrameLayout) this.b);
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        super.show();
        es7.e().k(es7.j1, 4);
    }

    @Override // ky0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G8));
        hashSet.add(Integer.valueOf(xtb.I5));
        hashSet.add(Integer.valueOf(xtb.F8));
        hashSet.add(Integer.valueOf(xtb.E8));
        hashSet.add(Integer.valueOf(xtb.Aj));
        hashSet.add(Integer.valueOf(xtb.l5));
    }

    public final void y0() {
        if (this.I1 != null) {
            TLRPC.TL_messages_stickerSet x0 = zg7.s1(this.a).x0(this.I1);
            this.I1 = x0;
            if (x0 == null) {
                dismiss();
            }
        }
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }

    public final void z0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(pf6.M0(2131748981, null));
            vub.X(textView, xtb.w6, this.H0);
            this.g2 = true;
            this.e2 = str;
            return;
        }
        jya jyaVar = this.d2;
        if (jyaVar != null) {
            ol.r(jyaVar);
            this.d2 = null;
            this.e2 = null;
            if (this.f2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.f2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(pf6.M0(2131748983, null));
            vub.X(textView, xtb.q5, this.H0);
            return;
        }
        this.g2 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                textView.setText(pf6.M0(2131748979, null));
                vub.X(textView, xtb.p7, this.H0);
                return;
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    textView.setText(pf6.M0(2131748983, null));
                    vub.X(textView, xtb.p7, this.H0);
                    return;
                }
            }
        }
        if (str == null || str.length() < 5) {
            textView.setText(pf6.M0(2131748977, null));
            vub.X(textView, xtb.p7, this.H0);
        } else {
            if (str.length() > 32) {
                textView.setText(pf6.M0(2131748978, null));
                vub.X(textView, xtb.p7, this.H0);
                return;
            }
            textView.setText(pf6.M0(2131748980, null));
            vub.X(textView, xtb.F6, this.H0);
            this.e2 = str;
            jya jyaVar2 = new jya((Object) this, (Object) str, (Object) textView, (byte) 12);
            this.d2 = jyaVar2;
            ol.e3(jyaVar2, 300L);
        }
    }

    public nab(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (stb) null, context, false);
        this.y1 = new AnimatorSet[2];
        this.z1 = new View[2];
        this.Z1 = true;
        this.b2 = new qp((byte) 8);
        this.c2 = new cab(this);
        F();
        this.D1 = (Activity) context;
        this.N1 = arrayList;
        this.Q1 = str;
        Utilities.e.c(new jya((Object) this, (Object) arrayList, (Object) arrayList2, (byte) 8));
        E0(context);
    }

    public nab(Context context, e eVar, TLRPC.InputStickerSet inputStickerSet, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, kab kabVar, stb stbVar) {
        super(1, stbVar, context, false);
        this.y1 = new AnimatorSet[2];
        this.z1 = new View[2];
        this.Z1 = true;
        this.b2 = new qp((byte) 8);
        this.c2 = new cab(this);
        F();
        this.R1 = kabVar;
        this.L1 = inputStickerSet;
        this.I1 = tL_messages_stickerSet;
        this.B1 = eVar;
        G0();
        E0(context);
    }
}
