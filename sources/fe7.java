// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ fe7(gj7 gj7Var, long j, String str, Runnable runnable, e eVar, esd esdVar, Runnable runnable2) {
        this.b = gj7Var;
        this.c = j;
        this.d = str;
        this.e = runnable;
        this.f = eVar;
        this.g = esdVar;
        this.h = runnable2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj5;
                o2c o2cVar = (o2c) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                r45 r45Var = (r45) obj;
                if (tL_error == null) {
                    ezc ezcVar = (ezc) tLObject;
                    if (o2cVar == null) {
                        int size = ezcVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                zsc zscVar = ezcVar.updates.get(i);
                                if (zscVar instanceof dwc) {
                                    ibc ibcVar = ((dwc) zscVar).message.action;
                                    if (ibcVar instanceof ybc) {
                                        photo = ibcVar.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (zscVar instanceof gwc) {
                                        ibc ibcVar2 = ((gwc) zscVar).message.action;
                                        if (ibcVar2 instanceof ybc) {
                                            photo = ibcVar2.photo;
                                            if (!(photo instanceof TLRPC.TL_photo)) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                }
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize y = og4.y(photo.sizes, yv7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                gj7Var.getFileLoader().getClass();
                                File M = og4.M(y, null, true, true);
                                gj7Var.getFileLoader().getClass();
                                og4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = emb.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String k2 = emb.k(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                xt5.z().O(k, k2, yt5.i(y, photo2), true);
                            }
                            TLRPC.PhotoSize y2 = og4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                gj7Var.getFileLoader().getClass();
                                File M2 = og4.M(y2, null, true, true);
                                gj7Var.getFileLoader().getClass();
                                og4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.d) != null) {
                                gj7Var.getFileLoader().getClass();
                                new File(str).renameTo(og4.M(videoSize, "mp4", true, true));
                            }
                            gj7Var.W0(-this.c);
                        }
                    }
                    gj7Var.f4(ezcVar, false);
                    nm.h3(new d77(gj7Var, r45Var, (byte) 15));
                    break;
                }
                break;
            case 1:
                gj7 gj7Var2 = (gj7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj3;
                esd esdVar = (esd) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (!emb.d(hqb.b, tLObject) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    nm.h3(new sg7((Object) gj7Var2, (Object) tL_error, (Object) eVar, (Object) esdVar, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    nm.h3(new kg7((Object) gj7Var2, this.c, (Object) this.d, (Object) runnable, (byte) 16));
                    break;
                }
            case 2:
                final c3b c3bVar = (c3b) obj5;
                final ze zeVar = (ze) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.d;
                final long j = this.c;
                nm.h3(new Runnable() { // from class: j0b
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0274  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d8  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0379  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x036a  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0266  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        nee neeVar;
                        TLRPC.Document document2;
                        String str5;
                        nee neeVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        c3b c3bVar2;
                        float f;
                        float f2;
                        boolean z;
                        zeVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof kgd;
                        c3b c3bVar3 = c3b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                c3bVar3.i().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        kgd kgdVar = (kgd) tLObject2;
                        dz0 h = g59.h(1, c3bVar3.K0, c3bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(c3bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        cg0 cg0Var = new cg0(c3bVar3.getContext());
                        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        s7b.m1(imageReceiver, document3, yv7.p2);
                        linearLayout.addView(cg0Var, nqh.t(yv7.p2, yv7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(c3bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        cke.X(textView, aje.Bi, c3bVar3.K0);
                        textView.setTypeface(nm.o());
                        textView.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
                        int M3 = nm.M(21.0f);
                        int i2 = aje.xi;
                        ShapeDrawable Z = aje.Z(M3, aje.u0(i2, c3bVar3.K0));
                        yje M4 = cke.M(i2);
                        wie wieVar = c3bVar3.K0;
                        textView.setBackground(Z);
                        cke.j(textView, Z, M4, null, wieVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, nqh.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(c3bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        cke.X(textView2, aje.d5, c3bVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, nqh.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = kgdVar.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            g59.q(null, null, 2131749249, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = kgdVar.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                g59.q(null, null, 2131749244, new Object[]{str8}, textView2);
                            } else {
                                g59.q(null, null, 2131749241, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(c3bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(c3bVar3, new ym5[1], frameLayout, (byte) 28);
                        nee neeVar3 = new nee(c3bVar3.getContext(), c3bVar3.K0);
                        frameLayout.addView(neeVar3, nqh.e(-1, -1, yv7.D1));
                        neeVar3.g(ki6.M0(2131749245, null), ki6.f0(kgdVar.initial_sale_date), null, null);
                        String M0 = ki6.M0(2131749246, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(kgdVar.initial_sale_stars);
                        sb3.append(" (~");
                        neeVar3.g(M0, s7b.j1(false, h50.k(sb3, ck0.h().e(kgdVar.initial_sale_price, kgdVar.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(kgdVar.flags, 1)) {
                            neeVar3.g(ki6.M0(2131749242, null), ki6.f0(kgdVar.last_sale_date), null, null);
                            int round = ((int) (Math.round((kgdVar.last_sale_price / kgdVar.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                neeVar = neeVar3;
                                neeVar.g(ki6.M0(2131749243, null), ck0.h().e(kgdVar.last_sale_price, kgdVar.currency), null, null);
                                if (TLObject.hasFlag(kgdVar.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    neeVar2 = neeVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    p0b p0bVar = new p0b(pVar, new r61[]{(r61) ((kee) r3.getChildAt(1)).getChildAt(0)}, kgdVar, str7, (byte) 0);
                                    nee neeVar4 = neeVar;
                                    TableRow f3 = neeVar4.f(ki6.M0(2131749240, null), ck0.h().e(kgdVar.floor_price, kgdVar.currency), "?", p0bVar, null);
                                    neeVar2 = neeVar4;
                                    f3.setOnClickListener(new dja(p0bVar, (byte) 9));
                                }
                                if (TLObject.hasFlag(kgdVar.flags, 8)) {
                                    p0b p0bVar2 = new p0b(pVar, new r61[]{(r61) ((kee) r3.getChildAt(1)).getChildAt(0)}, kgdVar, str7, (byte) 1);
                                    TableRow f4 = neeVar2.f(ki6.M0(2131749248, str5), ck0.h().e(kgdVar.average_price, kgdVar.currency), "?", p0bVar2, null);
                                    f4.setOnClickListener(new dja(p0bVar2, (byte) 10));
                                }
                                linearLayout.addView(frameLayout, nqh.t(-1, -2, 7, 0, 0, 0, 12));
                                if (kgdVar.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    v61 v61Var = new v61(c3bVar3.K0, c3bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) ki6.E(kgdVar.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new nn(document2, 1.5f, v61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) ki6.M0(2131749237, null));
                                    v61Var.i(nm.J2(spannableStringBuilder, false, nm.M(2.0f), nm.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    c3bVar2 = c3bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    v61Var.setOnClickListener(new uh(c3bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(v61Var, nqh.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    c3bVar2 = c3bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (kgdVar.fragment_listed_count > 0) {
                                    v61 v61Var2 = new v61(c3bVar2.K0, c3bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) ki6.E(kgdVar.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new nn(document2, 1.5f, v61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) ki6.M0(2131749238, str6));
                                    v61Var2.i(nm.J2(spannableStringBuilder2, false, nm.M(f2), nm.M(f)), false, z);
                                    v61Var2.setOnClickListener(new zx8(c3bVar2, kgdVar, (byte) 22));
                                    linearLayout.addView(v61Var2, nqh.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.Q = linearLayout;
                                h.show();
                            }
                            neeVar3.f(ki6.M0(2131749243, null), ck0.h().e(kgdVar.last_sale_price, kgdVar.currency), "+" + ki6.E(round, ' ') + "%", null, null);
                        }
                        neeVar = neeVar3;
                        if (TLObject.hasFlag(kgdVar.flags, 4)) {
                        }
                        if (TLObject.hasFlag(kgdVar.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, nqh.t(-1, -2, 7, 0, 0, 0, 12));
                        if (kgdVar.listed_count <= 0) {
                        }
                        if (kgdVar.fragment_listed_count > 0) {
                        }
                        h.Q = linearLayout;
                        h.show();
                    }
                });
                break;
            default:
                final i0f i0fVar = (i0f) obj5;
                final xa7 xa7Var = (xa7) obj4;
                final o31 o31Var = (o31) obj3;
                final xi8 xi8Var = (xi8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                i0fVar.getClass();
                boolean z = tLObject instanceof ied;
                final String str5 = this.d;
                final long j2 = this.c;
                if (!z) {
                    final byte b2 = 1;
                    nm.h3(new Runnable() { // from class: tze
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            xi8 xi8Var2 = xi8Var;
                            o31 o31Var2 = o31Var;
                            String str6 = str5;
                            xa7 xa7Var2 = xa7Var;
                            i0f i0fVar2 = i0fVar;
                            i0fVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = xa7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    i0fVar2.getMessagesStorage().d2(o31Var2.a, xa7Var2.k);
                                    i0fVar2.R.remove(o31Var2);
                                    nm.i3(xi8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = xa7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    i0fVar2.getMessagesStorage().d2(o31Var2.a, xa7Var2.k);
                                    i0fVar2.R.remove(o31Var2);
                                    nm.i3(xi8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((ied) tLObject).result;
                    if (arrayList.size() > 0) {
                        nm.h3(new mk3(i0fVar, xa7Var, str5, tL_textWithEntities, arrayList.get(0), o31Var, xi8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        nm.h3(new Runnable() { // from class: tze
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                xi8 xi8Var2 = xi8Var;
                                o31 o31Var2 = o31Var;
                                String str6 = str5;
                                xa7 xa7Var2 = xa7Var;
                                i0f i0fVar2 = i0fVar;
                                i0fVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = xa7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        i0fVar2.getMessagesStorage().d2(o31Var2.a, xa7Var2.k);
                                        i0fVar2.R.remove(o31Var2);
                                        nm.i3(xi8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = xa7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        i0fVar2.getMessagesStorage().d2(o31Var2.a, xa7Var2.k);
                                        i0fVar2.R.remove(o31Var2);
                                        nm.i3(xi8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ fe7(gj7 gj7Var, o2c o2cVar, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, r45 r45Var) {
        this.b = gj7Var;
        this.e = o2cVar;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.d = str;
        this.c = j;
        this.h = r45Var;
    }

    public /* synthetic */ fe7(c3b c3bVar, ze zeVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = c3bVar;
        this.e = zeVar;
        this.f = document;
        this.d = str;
        this.g = str2;
        this.h = str3;
        this.c = j;
    }

    public /* synthetic */ fe7(i0f i0fVar, xa7 xa7Var, String str, o31 o31Var, xi8 xi8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = i0fVar;
        this.e = xa7Var;
        this.d = str;
        this.f = o31Var;
        this.g = xi8Var;
        this.c = j;
        this.h = tL_textWithEntities;
    }
}
