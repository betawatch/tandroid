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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class a87 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ a87(rd7 rd7Var, long j, String str, Runnable runnable, e eVar, g4e g4eVar, Runnable runnable2) {
        this.b = rd7Var;
        this.c = j;
        this.d = str;
        this.e = runnable;
        this.f = eVar;
        this.g = g4eVar;
        this.h = runnable2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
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
                rd7 rd7Var = (rd7) obj5;
                oyb oybVar = (oyb) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                c55 c55Var = (c55) obj;
                if (bvbVar == null) {
                    k8d k8dVar = (k8d) tLObject;
                    if (oybVar == null) {
                        int size = k8dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                e2d e2dVar = k8dVar.updates.get(i);
                                if (e2dVar instanceof i5d) {
                                    b9c b9cVar = ((i5d) e2dVar).message.action;
                                    if (b9cVar instanceof t9c) {
                                        photo = b9cVar.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (e2dVar instanceof l5d) {
                                        b9c b9cVar2 = ((l5d) e2dVar).message.action;
                                        if (b9cVar2 instanceof t9c) {
                                            photo = b9cVar2.photo;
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
                            qnc y = sc4.y(photo.sizes, jq7.f2, false, null, false);
                            hbd hbdVar = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                rd7Var.getFileLoader().getClass();
                                File M = sc4.M(y, null, true, true);
                                rd7Var.getFileLoader().getClass();
                                sc4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = dja.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String k2 = dja.k(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                uo5.z().O(k, k2, vo5.h(y, photo2), true);
                            }
                            qnc y2 = sc4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                rd7Var.getFileLoader().getClass();
                                File M2 = sc4.M(y2, null, true, true);
                                rd7Var.getFileLoader().getClass();
                                sc4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (hbdVar != null && (str = this.d) != null) {
                                rd7Var.getFileLoader().getClass();
                                new File(str).renameTo(sc4.M(hbdVar, "mp4", true, true));
                            }
                            rd7Var.W0(-this.c);
                        }
                    }
                    rd7Var.d4(k8dVar, false);
                    pm.h3(new tz6(rd7Var, c55Var, (byte) 17));
                    break;
                }
                break;
            case 1:
                rd7 rd7Var2 = (rd7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj3;
                g4e g4eVar = (g4e) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (!dja.b(xfb.b, tLObject) && (bvbVar == null || !"USERNAME_NOT_MODIFIED".equals(bvbVar.text))) {
                    pm.h3(new ib7((Object) rd7Var2, (Object) bvbVar, (Object) eVar, (Object) g4eVar, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    pm.h3(new qa7((Object) rd7Var2, this.c, (Object) this.d, (Object) runnable, (byte) 16));
                    break;
                }
            case 2:
                final bta btaVar = (bta) obj5;
                final bf bfVar = (bf) obj4;
                final dsb dsbVar = (dsb) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.d;
                final long j = this.c;
                pm.h3(new Runnable() { // from class: qqa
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
                        rqe rqeVar;
                        dsb dsbVar2;
                        String str5;
                        rqe rqeVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        bta btaVar2;
                        float f;
                        float f2;
                        boolean z;
                        bfVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof dsd;
                        bta btaVar3 = bta.this;
                        if (!z2) {
                            bvb bvbVar2 = bvbVar;
                            if (bvbVar2 != null) {
                                btaVar3.j().f0(bvbVar2, false);
                                return;
                            }
                            return;
                        }
                        dsd dsdVar = (dsd) tLObject2;
                        ny0 g = s98.g(1, btaVar3.K0, btaVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(btaVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        vf0 vf0Var = new vf0(btaVar3.getContext());
                        ImageReceiver imageReceiver = vf0Var.getImageReceiver();
                        dsb dsbVar3 = dsbVar;
                        oxa.m1(imageReceiver, dsbVar3, jq7.p2);
                        linearLayout.addView(vf0Var, f2i.t(jq7.p2, jq7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(btaVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        fwe.X(textView, eve.Bi, btaVar3.K0);
                        textView.setTypeface(pm.o());
                        textView.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
                        int M3 = pm.M(21.0f);
                        int i2 = eve.xi;
                        ShapeDrawable Z = eve.Z(M3, eve.u0(i2, btaVar3.K0));
                        bwe M4 = fwe.M(i2);
                        ave aveVar = btaVar3.K0;
                        textView.setBackground(Z);
                        fwe.j(textView, Z, M4, null, aveVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, f2i.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(btaVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        fwe.X(textView2, eve.d5, btaVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, f2i.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = dsdVar.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            s98.p(null, null, 2131749249, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = dsdVar.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                s98.p(null, null, 2131749244, new Object[]{str8}, textView2);
                            } else {
                                s98.p(null, null, 2131749241, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(btaVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(btaVar3, new yh5[1], frameLayout, (byte) 28);
                        rqe rqeVar3 = new rqe(btaVar3.getContext(), btaVar3.K0);
                        frameLayout.addView(rqeVar3, f2i.e(-1, -1, jq7.D1));
                        rqeVar3.g(md6.M0(2131749245, null), md6.f0(dsdVar.initial_sale_date), null, null);
                        String M0 = md6.M0(2131749246, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(dsdVar.initial_sale_stars);
                        sb3.append(" (~");
                        rqeVar3.g(M0, oxa.j1(false, b50.k(sb3, vj0.h().e(dsdVar.initial_sale_price, dsdVar.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(dsdVar.flags, 1)) {
                            rqeVar3.g(md6.M0(2131749242, null), md6.f0(dsdVar.last_sale_date), null, null);
                            int round = ((int) (Math.round((dsdVar.last_sale_price / dsdVar.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                rqeVar = rqeVar3;
                                rqeVar.g(md6.M0(2131749243, null), vj0.h().e(dsdVar.last_sale_price, dsdVar.currency), null, null);
                                if (TLObject.hasFlag(dsdVar.flags, 4)) {
                                    dsbVar2 = dsbVar3;
                                    str5 = null;
                                    rqeVar2 = rqeVar;
                                    pVar = pVar2;
                                } else {
                                    dsbVar2 = dsbVar3;
                                    str5 = null;
                                    pVar = pVar2;
                                    xqa xqaVar = new xqa(pVar, new a61[]{(a61) ((oqe) r3.getChildAt(1)).getChildAt(0)}, dsdVar, str7, (byte) 0);
                                    rqe rqeVar4 = rqeVar;
                                    TableRow f3 = rqeVar4.f(md6.M0(2131749240, null), vj0.h().e(dsdVar.floor_price, dsdVar.currency), "?", xqaVar, null);
                                    rqeVar2 = rqeVar4;
                                    f3.setOnClickListener(new baa(xqaVar, (byte) 9));
                                }
                                if (TLObject.hasFlag(dsdVar.flags, 8)) {
                                    xqa xqaVar2 = new xqa(pVar, new a61[]{(a61) ((oqe) r3.getChildAt(1)).getChildAt(0)}, dsdVar, str7, (byte) 1);
                                    TableRow f4 = rqeVar2.f(md6.M0(2131749248, str5), vj0.h().e(dsdVar.average_price, dsdVar.currency), "?", xqaVar2, null);
                                    f4.setOnClickListener(new baa(xqaVar2, (byte) 10));
                                }
                                linearLayout.addView(frameLayout, f2i.t(-1, -2, 7, 0, 0, 0, 12));
                                if (dsdVar.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    e61 e61Var = new e61(btaVar3.K0, btaVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) md6.E(dsdVar.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new pn(dsbVar2, 1.5f, e61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) md6.M0(2131749237, null));
                                    e61Var.i(pm.J2(spannableStringBuilder, false, pm.M(2.0f), pm.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    btaVar2 = btaVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    e61Var.setOnClickListener(new yh(btaVar2, str7, j, (byte) 6));
                                    linearLayout.addView(e61Var, f2i.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    btaVar2 = btaVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (dsdVar.fragment_listed_count > 0) {
                                    e61 e61Var2 = new e61(btaVar2.K0, btaVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) md6.E(dsdVar.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new pn(dsbVar2, 1.5f, e61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) md6.M0(2131749238, str6));
                                    e61Var2.i(pm.J2(spannableStringBuilder2, false, pm.M(f2), pm.M(f)), false, z);
                                    e61Var2.setOnClickListener(new pr8(btaVar2, dsdVar, (byte) 20));
                                    linearLayout.addView(e61Var2, f2i.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                g.Q = linearLayout;
                                g.show();
                            }
                            rqeVar3.f(md6.M0(2131749243, null), vj0.h().e(dsdVar.last_sale_price, dsdVar.currency), "+" + md6.E(round, ' ') + "%", null, null);
                        }
                        rqeVar = rqeVar3;
                        if (TLObject.hasFlag(dsdVar.flags, 4)) {
                        }
                        if (TLObject.hasFlag(dsdVar.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, f2i.t(-1, -2, 7, 0, 0, 0, 12));
                        if (dsdVar.listed_count <= 0) {
                        }
                        if (dsdVar.fragment_listed_count > 0) {
                        }
                        g.Q = linearLayout;
                        g.show();
                    }
                });
                break;
            default:
                final fcf fcfVar = (fcf) obj5;
                final n57 n57Var = (n57) obj4;
                final y21 y21Var = (y21) obj3;
                final bd8 bd8Var = (bd8) obj2;
                h1d h1dVar = (h1d) obj;
                fcfVar.getClass();
                boolean z = tLObject instanceof vpd;
                final String str5 = this.d;
                final long j2 = this.c;
                if (!z) {
                    final byte b2 = 1;
                    pm.h3(new Runnable() { // from class: nbf
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            bd8 bd8Var2 = bd8Var;
                            y21 y21Var2 = y21Var;
                            String str6 = str5;
                            n57 n57Var2 = n57Var;
                            fcf fcfVar2 = fcfVar;
                            fcfVar2.getClass();
                            switch (b3) {
                                case 0:
                                    a9c a9cVar = n57Var2.k;
                                    a9cVar.translatedToLanguage = str6;
                                    a9cVar.translatedText = null;
                                    fcfVar2.getMessagesStorage().e2(y21Var2.a, n57Var2.k);
                                    fcfVar2.V.remove(y21Var2);
                                    pm.i3(bd8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    a9c a9cVar2 = n57Var2.k;
                                    a9cVar2.translatedToLanguage = str6;
                                    a9cVar2.translatedText = null;
                                    fcfVar2.getMessagesStorage().e2(y21Var2.a, n57Var2.k);
                                    fcfVar2.V.remove(y21Var2);
                                    pm.i3(bd8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<h1d> arrayList = ((vpd) tLObject).result;
                    if (arrayList.size() > 0) {
                        pm.h3(new sh3(fcfVar, n57Var, str5, h1dVar, arrayList.get(0), y21Var, bd8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        pm.h3(new Runnable() { // from class: nbf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                bd8 bd8Var2 = bd8Var;
                                y21 y21Var2 = y21Var;
                                String str6 = str5;
                                n57 n57Var2 = n57Var;
                                fcf fcfVar2 = fcfVar;
                                fcfVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        a9c a9cVar = n57Var2.k;
                                        a9cVar.translatedToLanguage = str6;
                                        a9cVar.translatedText = null;
                                        fcfVar2.getMessagesStorage().e2(y21Var2.a, n57Var2.k);
                                        fcfVar2.V.remove(y21Var2);
                                        pm.i3(bd8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        a9c a9cVar2 = n57Var2.k;
                                        a9cVar2.translatedToLanguage = str6;
                                        a9cVar2.translatedText = null;
                                        fcfVar2.getMessagesStorage().e2(y21Var2.a, n57Var2.k);
                                        fcfVar2.V.remove(y21Var2);
                                        pm.i3(bd8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ a87(rd7 rd7Var, oyb oybVar, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, c55 c55Var) {
        this.b = rd7Var;
        this.e = oybVar;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.d = str;
        this.c = j;
        this.h = c55Var;
    }

    public /* synthetic */ a87(bta btaVar, bf bfVar, dsb dsbVar, String str, String str2, String str3, long j) {
        this.b = btaVar;
        this.e = bfVar;
        this.f = dsbVar;
        this.d = str;
        this.g = str2;
        this.h = str3;
        this.c = j;
    }

    public /* synthetic */ a87(fcf fcfVar, n57 n57Var, String str, y21 y21Var, bd8 bd8Var, long j, h1d h1dVar) {
        this.b = fcfVar;
        this.e = n57Var;
        this.d = str;
        this.f = y21Var;
        this.g = bd8Var;
        this.c = j;
        this.h = h1dVar;
    }
}
