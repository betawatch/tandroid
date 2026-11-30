// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hmb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final kqb c;
    public final ala d;
    public final rb0 e;
    public final de0 f;
    public final bk8 h;
    public final hn n;
    public y57 r;
    public boolean s;
    public boolean w;
    public gfc x;
    public boolean y;

    public hmb(int i, long j, kqb kqbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = kqbVar;
        setOrientation(1);
        y81 y81Var = new y81((byte) 9, context, this);
        y81Var.U(ro8.d(null, i, j, pqb.I.o()));
        ala alaVar = new ala(context, i);
        this.d = alaVar;
        y81Var.addView(alaVar, que.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.f = de0Var;
        de0Var.setRoundRadius(gl.M(21.0f));
        y81Var.addView(de0Var, que.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(y81Var, que.r(-1, -2, 7));
        bk8 bk8Var = new bk8(context, 0, null, kqbVar);
        this.h = bk8Var;
        EditTextBoldCursor textView = bk8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        bk8Var.setTextRight(ep7.y1);
        ImageView k = me4.k(context, R.drawable.menu_delete_old);
        nrb.s(k, pqb.y6, kqbVar, PorterDuff.Mode.SRC_IN);
        bk8Var.addView(k, que.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        g1f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        hn hnVar = new hn(context, false, true, false);
        this.n = hnVar;
        hnVar.n = false;
        hnVar.setTypeface(gl.o());
        nrb.U(hnVar, pqb.q7, kqbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(17);
        hnVar.setAllowCancel(true);
        hnVar.setScaleProperty(0.6f);
        bk8Var.addView(hnVar, que.d(56, 50.0f, ep7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new si6(this, (byte) 17));
        addView(bk8Var, que.r(-1, -2, 7));
        alaVar.setDelegate(new vn4(this, textView, false, (byte) 28));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final kqb kqbVar) {
        String str2;
        int i2;
        nx0 nx0Var;
        int i3;
        int i4;
        boolean z4;
        nx0 nx0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        kqb kqbVar2 = kqbVar;
        TLRPC.Chat M0 = ce7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        nx0 h = ck9.h(1, kqbVar2, context, true);
        LinearLayout j2 = ck9.j(context, 1);
        h.O = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        de0 de0Var = new de0(context);
        de0Var.setImageResource(R.drawable.large_user_tag);
        de0Var.setBackground(pqb.K(gl.M(80.0f), i7));
        j2.addView(de0Var, que.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = pqb.G6;
        TextView b = y2f.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(sc6.M0(z5 ? 2131743922 : z ? 2131743930 : 2131743924, null));
        j2.addView(b, que.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = y2f.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(gl.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752164;
            } else if (z) {
                i5 = 2131752165;
            } else {
                str2 = "";
            }
            str2 = sc6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                nx0Var = h;
                spannableStringBuilder.setSpan(new fp4(pqb.ee, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(gl.H2(gl.T2(sc6.a0(null, null, !z5 ? 2131743923 : z ? 2131743931 : 2131743925, cec.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, que.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, que.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    emb embVar = new emb(context, i6);
                    embVar.setDelegate(new fmb(i4 == 1, z5));
                    gmb gmbVar = new gmb(context, kqbVar2, embVar);
                    gmbVar.U(ro8.d(null, i6, j, pqb.I.o()));
                    gmbVar.addView(embVar, que.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(gmbVar, que.q(0, -1, 1.0f, ep7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    gmbVar.setClipToOutline(true);
                    gmbVar.setOutlineProvider(new bmb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = ce7.s1(i6).y1(user.id);
                    tL_message.peer_id = ce7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    y57 y57Var = new y57(i6, tL_message, true, false);
                    y57Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new d68(gl.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new d68(gl.M(160.0f)), 2, 3, 33);
                    y57Var.v = spannableStringBuilder2;
                    embVar.f6 = true;
                    embVar.k6 = fd2.T(M0) && M0.megagroup;
                    y57Var.n0(null);
                    embVar.z3(y57Var, null, false, false, false, false);
                    embVar.setTranslationX(-gl.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    kqbVar2 = kqbVar;
                }
                d51 i9 = mqb.i(24, kqbVar, context, true);
                z4 = (!fd2.w(25, M0) && (!z || ((!z2 && z3) || cec.D(user)))) || (fd2.h(M0) && cec.D(user));
                if (!z4 && !fd2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = y2f.b(context, 12.0f, pqb.y6, false, null);
                    ck9.q(b3, 1, null, 2131752536);
                    j2.addView(b3, que.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(i9, que.t(-1, 48, 7, 16, 16, 16, 16));
                byte b4 = 1;
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i9.setText(kxa.l2(sc6.M0(2131743535, null)));
                    nx0 nx0Var3 = nx0Var;
                    i9.setOnClickListener(new slb(nx0Var3, zArr, b4));
                    nx0Var2 = nx0Var3;
                } else {
                    final nx0 nx0Var4 = nx0Var;
                    i9.setText(sc6.M0(cec.D(user) ? TextUtils.isEmpty(str) ? 2131743929 : 2131743927 : TextUtils.isEmpty(str) ? 2131743928 : 2131743926, null));
                    nx0Var2 = nx0Var4;
                    i9.setOnClickListener(new View.OnClickListener() { // from class: zlb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            nx0.this.dismiss();
                            hmb.c(context, i, j, user, str, z, z2, kqbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            ce7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                nx0Var2.Q0 = true;
                nx0Var2.t0(pqb.d6);
                nx0Var2.n(new qm1(zArr, (byte) 8));
                if (ce7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    nx0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, kqbVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        nx0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(pqb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new dmb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(gl.H2(gl.T2(sc6.a0(null, null, !z5 ? 2131743923 : z ? 2131743931 : 2131743925, cec.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, que.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, que.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        d51 i92 = mqb.i(24, kqbVar, context, true);
        if (fd2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = y2f.b(context, 12.0f, pqb.y6, false, null);
            ck9.q(b32, 1, null, 2131752536);
            j2.addView(b32, que.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(i92, que.t(-1, 48, 7, 16, 16, 16, 16));
        byte b42 = 1;
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        nx0Var2.Q0 = true;
        nx0Var2.t0(pqb.d6);
        nx0Var2.n(new qm1(zArr2, (byte) 8));
        if (ce7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        nx0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, kqb kqbVar) {
        ce7 s1 = ce7.s1(i);
        s1.M0(Long.valueOf(-j));
        nx0 h = ck9.h(1, kqbVar, context, true);
        LinearLayout j2 = ck9.j(context, 1);
        h.O = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = pqb.G6;
        TextView b = y2f.b(context, 20.0f, i2, true, null);
        b.setText(sc6.M0(2131748373, null));
        linearLayout.addView(b, que.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.SRC_IN);
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 1, gl.M(18.0f));
        jrb M = nrb.M(i3);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, kqbVar);
        linearLayout.addView(imageView, que.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, que.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final d51 i4 = mqb.i(24, kqbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i4.setText(sc6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748378 : z3 ? 2131748379 : 2131748380, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        hmb hmbVar = new hmb(i, j, kqbVar, context);
        hmbVar.setClipToOutline(true);
        hmbVar.setOutlineProvider(new cmb());
        nrb.h(pqb.d6, kqbVar, hmbVar);
        hmbVar.a(user, str, z, z2, new gfc() { // from class: ylb
            @Override // gfc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i4.i(sc6.M0((isEmpty && !z && z5) ? 2131748378 : z5 ? 2131748379 : 2131748380, null), true, true);
            }
        });
        j2.addView(hmbVar, que.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        xnb xnbVar = new xnb(22, kqbVar, context);
        xnbVar.setText(cec.D(user) ? sc6.M0(2131748375, null) : sc6.a0(null, null, 2131748374, cec.r(user)));
        j2.addView(xnbVar, que.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i4, que.t(-1, 48, 7, 14, 19, 14, 12));
        h.Q0 = true;
        h.t0(pqb.a7);
        i4.setOnClickListener(new bg1(i4, hmbVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, kqbVar));
        imageView.setOnClickListener(new qg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = hmbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, gfc gfcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = ce7.s1(i).y1(user.id);
        ce7 s1 = ce7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        y57 y57Var = new y57(i, tL_message, true, false);
        this.r = y57Var;
        y57Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = gl.q;
        spannableStringBuilder.setSpan(new d68((int) Math.min(point.x * 0.5f, gl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new d68((int) Math.min(point.x * 0.44f, gl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        ala alaVar = this.d;
        alaVar.f6 = z3;
        alaVar.k6 = fd2.T(M0) && M0.megagroup;
        this.r.n0(null);
        alaVar.z3(this.r, null, false, false, false, false);
        rb0 rb0Var = this.e;
        rb0Var.q(user);
        this.f.g(user, rb0Var);
        this.x = gfcVar;
        this.y = true;
        this.h.o(str, sc6.M0((!TextUtils.isEmpty(str) || z) ? 2131748376 : 2131748377, null), false);
        this.y = false;
    }
}
