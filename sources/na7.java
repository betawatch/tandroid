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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class na7 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ na7(gg7 gg7Var, long j, String str, Runnable runnable, e eVar, b4e b4eVar, Runnable runnable2) {
        this.b = gg7Var;
        this.c = j;
        this.d = str;
        this.e = runnable;
        this.f = eVar;
        this.g = b4eVar;
        this.h = runnable2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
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
                gg7 gg7Var = (gg7) obj5;
                j0c j0cVar = (j0c) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                u65 u65Var = (u65) obj;
                if (jxbVar == null) {
                    g8d g8dVar = (g8d) tLObject;
                    if (j0cVar == null) {
                        int size = g8dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                a2d a2dVar = g8dVar.updates.get(i);
                                if (a2dVar instanceof e5d) {
                                    gac gacVar = ((e5d) a2dVar).message.action;
                                    if (gacVar instanceof yac) {
                                        photo = gacVar.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (a2dVar instanceof h5d) {
                                        gac gacVar2 = ((h5d) a2dVar).message.action;
                                        if (gacVar2 instanceof yac) {
                                            photo = gacVar2.photo;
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
                            TLRPC.PhotoSize y = le4.y(photo.sizes, ws7.f2, false, null, false);
                            dbd dbdVar = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                gg7Var.getFileLoader().getClass();
                                File M = le4.M(y, null, true, true);
                                gg7Var.getFileLoader().getClass();
                                le4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = loa.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String l2 = loa.l(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                sq5.z().O(l, l2, tq5.j(y, photo2), true);
                            }
                            TLRPC.PhotoSize y2 = le4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                gg7Var.getFileLoader().getClass();
                                File M2 = le4.M(y2, null, true, true);
                                gg7Var.getFileLoader().getClass();
                                le4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (dbdVar != null && (str = this.d) != null) {
                                gg7Var.getFileLoader().getClass();
                                new File(str).renameTo(le4.M(dbdVar, "mp4", true, true));
                            }
                            gg7Var.W0(-this.c);
                        }
                    }
                    gg7Var.d4(g8dVar, false);
                    pm.h3(new a27(gg7Var, u65Var, (byte) 17));
                    break;
                }
                break;
            case 1:
                gg7 gg7Var2 = (gg7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj3;
                b4e b4eVar = (b4e) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (!loa.d(flb.b, tLObject) && (jxbVar == null || !"USERNAME_NOT_MODIFIED".equals(jxbVar.text))) {
                    pm.h3(new vd7((Object) gg7Var2, (Object) jxbVar, (Object) eVar, (Object) b4eVar, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    pm.h3(new dd7((Object) gg7Var2, this.c, (Object) this.d, (Object) runnable, (byte) 16));
                    break;
                }
            case 2:
                final zxa zxaVar = (zxa) obj5;
                final bf bfVar = (bf) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.d;
                final long j = this.c;
                pm.h3(new Runnable() { // from class: pva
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
                        mqe mqeVar;
                        TLRPC.Document document2;
                        String str5;
                        mqe mqeVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        zxa zxaVar2;
                        float f;
                        float f2;
                        boolean z;
                        bfVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof yrd;
                        zxa zxaVar3 = zxa.this;
                        if (!z2) {
                            jxb jxbVar2 = jxbVar;
                            if (jxbVar2 != null) {
                                zxaVar3.j().f0(jxbVar2, false);
                                return;
                            }
                            return;
                        }
                        yrd yrdVar = (yrd) tLObject2;
                        sy0 g = dd8.g(1, zxaVar3.K0, zxaVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(zxaVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        wf0 wf0Var = new wf0(zxaVar3.getContext());
                        ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        n2b.n1(imageReceiver, document3, ws7.p2);
                        linearLayout.addView(wf0Var, g2i.t(ws7.p2, ws7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(zxaVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        bwe.X(textView, ave.Bi, zxaVar3.K0);
                        textView.setTypeface(pm.o());
                        textView.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
                        int M3 = pm.M(21.0f);
                        int i2 = ave.xi;
                        ShapeDrawable Z = ave.Z(M3, ave.u0(i2, zxaVar3.K0));
                        xve M4 = bwe.M(i2);
                        wue wueVar = zxaVar3.K0;
                        textView.setBackground(Z);
                        bwe.j(textView, Z, M4, null, wueVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, g2i.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(zxaVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        bwe.X(textView2, ave.d5, zxaVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, g2i.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = yrdVar.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            dd8.p(null, null, 2131749249, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = yrdVar.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                dd8.p(null, null, 2131749244, new Object[]{str8}, textView2);
                            } else {
                                dd8.p(null, null, 2131749241, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(zxaVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(zxaVar3, new wj5[1], frameLayout, (byte) 28);
                        mqe mqeVar3 = new mqe(zxaVar3.getContext(), zxaVar3.K0);
                        frameLayout.addView(mqeVar3, g2i.e(-1, -1, ws7.D1));
                        mqeVar3.g(rf6.M0(2131749245, null), rf6.f0(yrdVar.initial_sale_date), null, null);
                        String M0 = rf6.M0(2131749246, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(yrdVar.initial_sale_stars);
                        sb3.append(" (~");
                        mqeVar3.g(M0, n2b.j1(false, c50.k(sb3, wj0.h().e(yrdVar.initial_sale_price, yrdVar.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(yrdVar.flags, 1)) {
                            mqeVar3.g(rf6.M0(2131749242, null), rf6.f0(yrdVar.last_sale_date), null, null);
                            int round = ((int) (Math.round((yrdVar.last_sale_price / yrdVar.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                mqeVar = mqeVar3;
                                mqeVar.g(rf6.M0(2131749243, null), wj0.h().e(yrdVar.last_sale_price, yrdVar.currency), null, null);
                                if (TLObject.hasFlag(yrdVar.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    mqeVar2 = mqeVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    tva tvaVar = new tva(pVar, new g61[]{(g61) ((jqe) r3.getChildAt(1)).getChildAt(0)}, yrdVar, str7, (byte) 0);
                                    mqe mqeVar4 = mqeVar;
                                    TableRow f3 = mqeVar4.f(rf6.M0(2131749240, null), wj0.h().e(yrdVar.floor_price, yrdVar.currency), "?", tvaVar, null);
                                    mqeVar2 = mqeVar4;
                                    f3.setOnClickListener(new nea(tvaVar, (byte) 9));
                                }
                                if (TLObject.hasFlag(yrdVar.flags, 8)) {
                                    tva tvaVar2 = new tva(pVar, new g61[]{(g61) ((jqe) r3.getChildAt(1)).getChildAt(0)}, yrdVar, str7, (byte) 1);
                                    TableRow f4 = mqeVar2.f(rf6.M0(2131749248, str5), wj0.h().e(yrdVar.average_price, yrdVar.currency), "?", tvaVar2, null);
                                    f4.setOnClickListener(new nea(tvaVar2, (byte) 10));
                                }
                                linearLayout.addView(frameLayout, g2i.t(-1, -2, 7, 0, 0, 0, 12));
                                if (yrdVar.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    k61 k61Var = new k61(zxaVar3.K0, zxaVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) rf6.E(yrdVar.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new pn(document2, 1.5f, k61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) rf6.M0(2131749237, null));
                                    k61Var.i(pm.J2(spannableStringBuilder, false, pm.M(2.0f), pm.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    zxaVar2 = zxaVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    k61Var.setOnClickListener(new wh(zxaVar2, str7, j, (byte) 6));
                                    linearLayout.addView(k61Var, g2i.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    zxaVar2 = zxaVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (yrdVar.fragment_listed_count > 0) {
                                    k61 k61Var2 = new k61(zxaVar2.K0, zxaVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) rf6.E(yrdVar.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new pn(document2, 1.5f, k61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) rf6.M0(2131749238, str6));
                                    k61Var2.i(pm.J2(spannableStringBuilder2, false, pm.M(f2), pm.M(f)), false, z);
                                    k61Var2.setOnClickListener(new su8(zxaVar2, yrdVar, (byte) 20));
                                    linearLayout.addView(k61Var2, g2i.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                g.Q = linearLayout;
                                g.show();
                            }
                            mqeVar3.f(rf6.M0(2131749243, null), wj0.h().e(yrdVar.last_sale_price, yrdVar.currency), "+" + rf6.E(round, ' ') + "%", null, null);
                        }
                        mqeVar = mqeVar3;
                        if (TLObject.hasFlag(yrdVar.flags, 4)) {
                        }
                        if (TLObject.hasFlag(yrdVar.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, g2i.t(-1, -2, 7, 0, 0, 0, 12));
                        if (yrdVar.listed_count <= 0) {
                        }
                        if (yrdVar.fragment_listed_count > 0) {
                        }
                        g.Q = linearLayout;
                        g.show();
                    }
                });
                break;
            default:
                final ecf ecfVar = (ecf) obj5;
                final z77 z77Var = (z77) obj4;
                final d31 d31Var = (d31) obj3;
                final uf8 uf8Var = (uf8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                ecfVar.getClass();
                boolean z = tLObject instanceof qpd;
                final String str5 = this.d;
                final long j2 = this.c;
                if (!z) {
                    final byte b2 = 1;
                    pm.h3(new Runnable() { // from class: nbf
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            uf8 uf8Var2 = uf8Var;
                            d31 d31Var2 = d31Var;
                            String str6 = str5;
                            z77 z77Var2 = z77Var;
                            ecf ecfVar2 = ecfVar;
                            ecfVar2.getClass();
                            switch (b3) {
                                case 0:
                                    fac facVar = z77Var2.k;
                                    facVar.translatedToLanguage = str6;
                                    facVar.translatedText = null;
                                    ecfVar2.getMessagesStorage().e2(d31Var2.a, z77Var2.k);
                                    ecfVar2.V.remove(d31Var2);
                                    pm.i3(uf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    fac facVar2 = z77Var2.k;
                                    facVar2.translatedToLanguage = str6;
                                    facVar2.translatedText = null;
                                    ecfVar2.getMessagesStorage().e2(d31Var2.a, z77Var2.k);
                                    ecfVar2.V.remove(d31Var2);
                                    pm.i3(uf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((qpd) tLObject).result;
                    if (arrayList.size() > 0) {
                        pm.h3(new vi3(ecfVar, z77Var, str5, tL_textWithEntities, arrayList.get(0), d31Var, uf8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        pm.h3(new Runnable() { // from class: nbf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                uf8 uf8Var2 = uf8Var;
                                d31 d31Var2 = d31Var;
                                String str6 = str5;
                                z77 z77Var2 = z77Var;
                                ecf ecfVar2 = ecfVar;
                                ecfVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        fac facVar = z77Var2.k;
                                        facVar.translatedToLanguage = str6;
                                        facVar.translatedText = null;
                                        ecfVar2.getMessagesStorage().e2(d31Var2.a, z77Var2.k);
                                        ecfVar2.V.remove(d31Var2);
                                        pm.i3(uf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        fac facVar2 = z77Var2.k;
                                        facVar2.translatedToLanguage = str6;
                                        facVar2.translatedText = null;
                                        ecfVar2.getMessagesStorage().e2(d31Var2.a, z77Var2.k);
                                        ecfVar2.V.remove(d31Var2);
                                        pm.i3(uf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ na7(gg7 gg7Var, j0c j0cVar, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, u65 u65Var) {
        this.b = gg7Var;
        this.e = j0cVar;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.d = str;
        this.c = j;
        this.h = u65Var;
    }

    public /* synthetic */ na7(zxa zxaVar, bf bfVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = zxaVar;
        this.e = bfVar;
        this.f = document;
        this.d = str;
        this.g = str2;
        this.h = str3;
        this.c = j;
    }

    public /* synthetic */ na7(ecf ecfVar, z77 z77Var, String str, d31 d31Var, uf8 uf8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = ecfVar;
        this.e = z77Var;
        this.d = str;
        this.f = d31Var;
        this.g = uf8Var;
        this.c = j;
        this.h = tL_textWithEntities;
    }
}
