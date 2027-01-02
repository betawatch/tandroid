// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class o5a implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ n57 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ o5a(u6a u6aVar, p7e p7eVar, TLMethod tLMethod, n57 n57Var, String str, k6a k6aVar, boolean z, k6a k6aVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = u6aVar;
        this.l = p7eVar;
        this.c = tLMethod;
        this.d = n57Var;
        this.e = str;
        this.f = k6aVar;
        this.g = z;
        this.h = k6aVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        final boolean z;
        byte b;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.j;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.l;
        switch (b2) {
            case 0:
                final p7e p7eVar = (p7e) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final k6a k6aVar = (k6a) obj3;
                final k6a k6aVar2 = (k6a) obj2;
                final HashMap hashMap = (HashMap) obj;
                final byte b3 = 1;
                final u6a u6aVar = this.b;
                final n57 n57Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                pm.h3(new Runnable() { // from class: y5a
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = p7eVar;
                        Object obj7 = tLObject;
                        switch (b4) {
                            case 0:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                ave resourceProvider = eVar.getResourceProvider();
                                wk j = wk.j(((t1c) tLObject2).ton_amount, xk.b);
                                u6a u6aVar2 = u6aVar;
                                TLMethod tLMethod2 = tLMethod;
                                n57 n57Var2 = n57Var;
                                new dpe(context, resourceProvider, j, new p5a(u6aVar2, tLMethod2, n57Var2, str, k6aVar, z3, k6aVar2, obj6, hashMap, z4, (byte) 2)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(n57Var2);
                                u6aVar2.g(arrayList);
                                break;
                            default:
                                TLObject tLObject3 = (TLObject) obj7;
                                p7e p7eVar2 = (p7e) tLObject2;
                                boolean z5 = tLObject3 instanceof kec;
                                u6a u6aVar3 = u6aVar;
                                TLMethod tLMethod3 = tLMethod;
                                n57 n57Var3 = n57Var;
                                String str2 = str;
                                k6a k6aVar3 = k6aVar;
                                boolean z6 = z3;
                                k6a k6aVar4 = k6aVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (!z5) {
                                    if (!(tLObject3 instanceof zec)) {
                                        if (k6aVar4 != null) {
                                            k6aVar4.c();
                                            break;
                                        }
                                    } else {
                                        TLRPC.Photo photo = ((zec) tLObject3).photo;
                                        h3c h3cVar = new h3c((byte) 0);
                                        h3cVar.id = photo.id;
                                        h3cVar.access_hash = photo.access_hash;
                                        h3cVar.file_reference = photo.file_reference;
                                        o1c o1cVar = new o1c();
                                        o1cVar.id = h3cVar;
                                        p7eVar2.answer.input_media = o1cVar;
                                        u6aVar3.N(tLMethod3, n57Var3, str2, k6aVar3, z6, k6aVar4, obj8, hashMap2, z7);
                                        break;
                                    }
                                } else {
                                    dsb dsbVar = ((kec) tLObject3).document;
                                    izb izbVar = new izb((byte) 0);
                                    izbVar.id = dsbVar.id;
                                    izbVar.access_hash = dsbVar.access_hash;
                                    izbVar.file_reference = dsbVar.file_reference;
                                    f1c f1cVar = new f1c();
                                    f1cVar.id = izbVar;
                                    p7eVar2.answer.input_media = f1cVar;
                                    u6aVar3.N(tLMethod3, n57Var3, str2, k6aVar3, z6, k6aVar4, obj8, hashMap2, z7);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final k6a k6aVar3 = (k6a) obj3;
                final k6a k6aVar4 = (k6a) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                a9c a9cVar = (a9c) obj5;
                final u6a u6aVar2 = this.b;
                final n57 n57Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (bvbVar != null && ((((z2 = tLMethod2 instanceof cfe)) || (tLMethod2 instanceof d6e) || (tLMethod2 instanceof d9e) || (tLMethod2 instanceof p7e)) && ud4.r(bvbVar.text))) {
                    String str3 = bvbVar.text;
                    if (str3 == null || !ud4.r(str3)) {
                        z = z6;
                        b = 0;
                    } else {
                        b = 0;
                        if (!str3.endsWith("COVER_EXPIRED")) {
                            z = z6;
                        } else if (z2) {
                            c1c c1cVar = ((cfe) tLMethod2).media;
                            if (c1cVar instanceof w1c) {
                                ((w1c) c1cVar).video_cover = null;
                            } else if (c1cVar instanceof f1c) {
                                ((f1c) c1cVar).video_cover = null;
                            } else {
                                if (c1cVar instanceof g1c) {
                                    ((g1c) c1cVar).video_cover = null;
                                }
                                z = z6;
                            }
                            u6aVar2.N(tLMethod2, n57Var2, str2, k6aVar3, z5, k6aVar4, obj7, hashMap2, z6);
                            break;
                        } else if (tLMethod2 instanceof d6e) {
                            c1c c1cVar2 = ((d6e) tLMethod2).media;
                            if (c1cVar2 instanceof w1c) {
                                ((w1c) c1cVar2).video_cover = null;
                            } else if (c1cVar2 instanceof f1c) {
                                ((f1c) c1cVar2).video_cover = null;
                            } else {
                                if (c1cVar2 instanceof g1c) {
                                    ((g1c) c1cVar2).video_cover = null;
                                }
                                z = z6;
                            }
                            u6aVar2.N(tLMethod2, n57Var2, str2, k6aVar3, z5, k6aVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof d9e) {
                            c1c c1cVar3 = ((d9e) tLMethod2).media;
                            if (c1cVar3 instanceof w1c) {
                                ((w1c) c1cVar3).video_cover = null;
                            } else if (c1cVar3 instanceof f1c) {
                                ((f1c) c1cVar3).video_cover = null;
                            } else {
                                if (c1cVar3 instanceof g1c) {
                                    ((g1c) c1cVar3).video_cover = null;
                                }
                                z = z6;
                            }
                            u6aVar2.N(tLMethod2, n57Var2, str2, k6aVar3, z5, k6aVar4, obj7, hashMap2, z6);
                        } else {
                            if (tLMethod2 instanceof p7e) {
                                c1c c1cVar4 = ((p7e) tLMethod2).answer.input_media;
                                if (c1cVar4 instanceof w1c) {
                                    ((w1c) c1cVar4).video_cover = null;
                                } else if (c1cVar4 instanceof f1c) {
                                    ((f1c) c1cVar4).video_cover = null;
                                } else if (c1cVar4 instanceof g1c) {
                                    ((g1c) c1cVar4).video_cover = null;
                                }
                                u6aVar2.N(tLMethod2, n57Var2, str2, k6aVar3, z5, k6aVar4, obj7, hashMap2, z6);
                            }
                            z = z6;
                        }
                    }
                    if (obj7 == null) {
                        if (k6aVar4 != null) {
                            pm.h3(new fb7((Object) u6aVar2, (Object) a9cVar, z, (Object) tLMethod2, (Object) k6aVar4, (byte) 19));
                            break;
                        }
                    } else {
                        ud4 fileRefController = u6aVar2.getFileRefController();
                        Boolean valueOf = Boolean.valueOf(z5);
                        Boolean valueOf2 = Boolean.valueOf(z);
                        Object[] objArr = new Object[7];
                        objArr[b] = tLMethod2;
                        objArr[1] = n57Var2;
                        objArr[2] = str2;
                        objArr[3] = k6aVar3;
                        objArr[4] = valueOf;
                        objArr[5] = k6aVar4;
                        objArr[6] = valueOf2;
                        fileRefController.u(objArr, obj7);
                        break;
                    }
                } else {
                    z = z6;
                    b = 0;
                }
                if (bvbVar != null && (tLMethod2 instanceof cfe)) {
                    cfe cfeVar = (cfe) tLMethod2;
                    if (cfeVar.media instanceof t1c) {
                        if ("GAME_HASH_INVALID".equalsIgnoreCase(bvbVar.text)) {
                            u6aVar2.getConnectionsManager().sendRequestTyped(new j9e((byte) 3), new mc(b), new qjf() { // from class: x5a
                                @Override // qjf
                                public final void a(Object obj8, Object obj9) {
                                    pmd pmdVar = (pmd) obj8;
                                    if (pmdVar instanceof qmd) {
                                        String str4 = ((qmd) pmdVar).game_hash;
                                        cfe cfeVar2 = (cfe) tLMethod2;
                                        c1c c1cVar5 = cfeVar2.media;
                                        if (c1cVar5 instanceof t1c) {
                                            ((t1c) c1cVar5).game_hash = str4;
                                        }
                                        u6a.this.N(cfeVar2, n57Var2, str2, k6aVar3, z5, k6aVar4, obj7, hashMap2, z);
                                    }
                                }
                            });
                            break;
                        } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(bvbVar.text)) {
                            final t1c t1cVar = (t1c) cfeVar.media;
                            final e T = LaunchActivity.T();
                            if (T != null) {
                                final byte b4 = 0;
                                final boolean z7 = z;
                                pm.h3(new Runnable() { // from class: y5a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLObject tLObject2 = t1cVar;
                                        Object obj72 = T;
                                        switch (b42) {
                                            case 0:
                                                e eVar = (e) obj72;
                                                Context context = eVar.getContext();
                                                ave resourceProvider = eVar.getResourceProvider();
                                                wk j = wk.j(((t1c) tLObject2).ton_amount, xk.b);
                                                u6a u6aVar22 = u6aVar2;
                                                TLMethod tLMethod22 = tLMethod2;
                                                n57 n57Var22 = n57Var2;
                                                new dpe(context, resourceProvider, j, new p5a(u6aVar22, tLMethod22, n57Var22, str2, k6aVar3, z5, k6aVar4, obj7, hashMap2, z7, (byte) 2)).show();
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(n57Var22);
                                                u6aVar22.g(arrayList);
                                                break;
                                            default:
                                                TLObject tLObject3 = (TLObject) obj72;
                                                p7e p7eVar2 = (p7e) tLObject2;
                                                boolean z52 = tLObject3 instanceof kec;
                                                u6a u6aVar3 = u6aVar2;
                                                TLMethod tLMethod3 = tLMethod2;
                                                n57 n57Var3 = n57Var2;
                                                String str22 = str2;
                                                k6a k6aVar32 = k6aVar3;
                                                boolean z62 = z5;
                                                k6a k6aVar42 = k6aVar4;
                                                Object obj8 = obj7;
                                                HashMap hashMap22 = hashMap2;
                                                boolean z72 = z7;
                                                if (!z52) {
                                                    if (!(tLObject3 instanceof zec)) {
                                                        if (k6aVar42 != null) {
                                                            k6aVar42.c();
                                                            break;
                                                        }
                                                    } else {
                                                        TLRPC.Photo photo = ((zec) tLObject3).photo;
                                                        h3c h3cVar = new h3c((byte) 0);
                                                        h3cVar.id = photo.id;
                                                        h3cVar.access_hash = photo.access_hash;
                                                        h3cVar.file_reference = photo.file_reference;
                                                        o1c o1cVar = new o1c();
                                                        o1cVar.id = h3cVar;
                                                        p7eVar2.answer.input_media = o1cVar;
                                                        u6aVar3.N(tLMethod3, n57Var3, str22, k6aVar32, z62, k6aVar42, obj8, hashMap22, z72);
                                                        break;
                                                    }
                                                } else {
                                                    dsb dsbVar = ((kec) tLObject3).document;
                                                    izb izbVar = new izb((byte) 0);
                                                    izbVar.id = dsbVar.id;
                                                    izbVar.access_hash = dsbVar.access_hash;
                                                    izbVar.file_reference = dsbVar.file_reference;
                                                    f1c f1cVar = new f1c();
                                                    f1cVar.id = izbVar;
                                                    p7eVar2.answer.input_media = f1cVar;
                                                    u6aVar3.N(tLMethod3, n57Var3, str22, k6aVar32, z62, k6aVar42, obj8, hashMap22, z72);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                tLMethod2 = tLMethod2;
                            }
                        }
                    }
                }
                if (!(tLMethod2 instanceof p7e)) {
                    if (!(tLMethod2 instanceof d9e)) {
                        pm.h3(new z5a(u6aVar2, z, bvbVar, a9cVar, tLObject, n57Var2, hashMap2, str2, tLMethod2));
                        break;
                    } else {
                        pm.h3(new z5a(u6aVar2, bvbVar, a9cVar, tLObject, n57Var2, str2, hashMap2, z, tLMethod2));
                        break;
                    }
                } else {
                    pm.h3(new s5a(u6aVar2, bvbVar, a9cVar, tLObject, n57Var2, str2, hashMap2, z, tLMethod2));
                    break;
                }
                break;
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final ku1 ku1Var = (ku1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final yyb yybVar = (yyb) obj;
                final u6a u6aVar3 = this.b;
                final String str4 = this.e;
                final boolean z8 = this.g;
                final n57 n57Var3 = this.d;
                final boolean z9 = this.k;
                pm.h3(new Runnable() { // from class: h6a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        kz1 kz1Var;
                        final u6a u6aVar4 = u6a.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z10 = z8;
                        TLObject tLObject2 = tLObject;
                        final n57 n57Var4 = n57Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final ku1 ku1Var2 = ku1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        bvb bvbVar2 = bvbVar;
                        yyb yybVar2 = yybVar;
                        final boolean z11 = z9;
                        u6aVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z10 && tLObject2 == null) {
                            u6aVar4.m0(false, n57Var4, keyboardButtonProto2, null, null, ku1Var2);
                            return;
                        }
                        if (tLObject2 == null) {
                            if (bvbVar2 == null || ku1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(bvbVar2.text)) {
                                if (yybVar2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ku1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = md6.M0(2131752965, null);
                                    alertDialog$Builder.a.X = pm.X2(md6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder.j(md6.M0(2131752963, null), new nh(u6aVar4, z11, n57Var4, keyboardButtonProto2, ku1Var2));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    ku1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(bvbVar2.text) && !bvbVar2.text.startsWith("PASSWORD_TOO_FRESH_") && !bvbVar2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(bvbVar2.text)) {
                                    ConnectionsManager.getInstance(u6aVar4.currentAccount).sendRequest(new ywd(), new RequestDelegate() { // from class: b5a
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject3, bvb bvbVar3) {
                                            pm.h3(new wr6(u6aVar4, bvbVar3, tLObject3, twoStepVerificationActivity2, z11, n57Var4, keyboardButtonProto2, ku1Var2));
                                        }
                                    }, 8);
                                    return;
                                } else {
                                    if (twoStepVerificationActivity2 != null) {
                                        twoStepVerificationActivity2.B0();
                                        twoStepVerificationActivity2.finishFragment();
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ku1Var2.getParentActivity());
                            alertDialog$Builder2.a.V = md6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(ku1Var2.getParentActivity());
                            linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(ku1Var2.getParentActivity());
                            int i = eve.d5;
                            fwe.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((md6.a0 ? 5 : 3) | 48);
                            s98.p("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView);
                            linearLayout.addView(textView, f2i.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(ku1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(ku1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            fwe.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(ku1Var2.getParentActivity());
                            fwe.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((md6.a0 ? 5 : 3) | 48);
                            textView2.setText(pm.X2(md6.M0(2131751223, null)));
                            if (md6.a0) {
                                linearLayout2.addView(textView2, f2i.o(-1, -2));
                                linearLayout2.addView(imageView, f2i.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, f2i.o(-2, -2));
                                linearLayout2.addView(textView2, f2i.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(ku1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(ku1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
                            fwe.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(ku1Var2.getParentActivity());
                            fwe.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((md6.a0 ? 5 : 3) | 48);
                            textView3.setText(pm.X2(md6.M0(2131751222, null)));
                            if (md6.a0) {
                                linearLayout3.addView(textView3, f2i.o(-1, -2));
                                linearLayout3.addView(imageView2, f2i.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, f2i.o(-2, -2));
                                linearLayout3.addView(textView3, f2i.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(bvbVar2.text)) {
                                alertDialog$Builder2.j(md6.M0(2131751214, null), new ip1(ku1Var2, (byte) 6));
                                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                            } else {
                                TextView textView4 = new TextView(ku1Var2.getParentActivity());
                                fwe.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                s98.o(textView4, (md6.a0 ? 5 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(md6.M0(2131747363, null), null);
                            }
                            ku1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.B0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long d1 = n57Var4.d1();
                        long j = n57Var4.k.via_bot_id;
                        if (j != 0) {
                            d1 = j;
                        }
                        if (d1 > 0) {
                            w8d b22 = u6aVar4.getMessagesController().b2(Long.valueOf(d1));
                            if (b22 != null) {
                                str5 = wu2.m(0, b22.first_name, b22.last_name);
                            }
                            str5 = null;
                        } else {
                            jlb O0 = u6aVar4.getMessagesController().O0(Long.valueOf(-d1));
                            if (O0 != null) {
                                str5 = O0.title;
                            }
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "bot";
                        }
                        jxb jxbVar = (jxb) ovd.b(keyboardButtonProto2, jxb.class);
                        if (jxbVar != null) {
                            if (tLObject2 instanceof v8d) {
                                q5i.b(false, u6aVar4.currentAccount, (lee) tLObjectArr2[0], (v8d) tLObject2, jxbVar.url, null, null, false, null);
                                return;
                            } else if (tLObject2 instanceof t8d) {
                                q5i.b(false, u6aVar4.currentAccount, (lee) tLObjectArr2[0], (t8d) tLObject2, jxbVar.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject2 instanceof u8d) {
                                    sk.n0(ku1Var2, jxbVar.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (ovd.d(keyboardButtonProto2, cxb.class)) {
                            if (tLObject2 instanceof pqd) {
                                nva.v(u6aVar4.currentAccount, false).X(n57Var4, ((whe) tLObjectArr2[0]).invoice, (pqd) tLObject2, new a5a(u6aVar4, str6, list2, (byte) 0), new rn0((byte) 27));
                                return;
                            }
                            if (tLObject2 instanceof mqd) {
                                mqd mqdVar = (mqd) tLObject2;
                                u6aVar4.getMessagesController().o4(mqdVar.users, false);
                                ku1Var2.presentFragment(new m(mqdVar, n57Var4, null, ku1Var2));
                                return;
                            } else if (!(tLObject2 instanceof sqd)) {
                                if (tLObject2 instanceof qqd) {
                                    ku1Var2.presentFragment(new m((qqd) tLObject2));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.N1;
                                if (context == null) {
                                    context = a.b;
                                }
                                oxa.v1(context, u6aVar4.currentAccount, (sqd) tLObject2, null);
                                return;
                            }
                        }
                        nld nldVar = (nld) tLObject2;
                        dxb dxbVar = (dxb) ovd.b(keyboardButtonProto2, dxb.class);
                        if (!z10 && nldVar.cache_time != 0 && (dxbVar == null || !dxbVar.requires_password)) {
                            u6aVar4.getMessagesStorage().B1(str6, nldVar);
                        }
                        String str7 = nldVar.message;
                        if (str7 == null) {
                            if (nldVar.url == null || ku1Var2.getParentActivity() == null) {
                                return;
                            }
                            w8d b23 = u6aVar4.getMessagesController().b2(Long.valueOf(d1));
                            boolean z12 = b23 != null && b23.verified;
                            if (!ovd.d(keyboardButtonProto2, gxb.class)) {
                                sk.n0(ku1Var2, nldVar.url, false, false);
                                return;
                            }
                            fec fecVar = n57Var4.k.media;
                            cwb cwbVar = fecVar instanceof oec ? fecVar.game : null;
                            if (cwbVar != null) {
                                ku1Var2.Fc(cwbVar, n57Var4, nldVar.url, !z12 && tm6.z("askgame_", d1, rd7.w1(u6aVar4.currentAccount).c4, true), d1);
                                return;
                            }
                            return;
                        }
                        if (nldVar.alert) {
                            if (ku1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ku1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = str5;
                                alertDialog$Builder3.j(md6.M0(2131747363, null), null);
                                String str8 = nldVar.message;
                                bf bfVar = alertDialog$Builder3.a;
                                bfVar.X = str8;
                                ku1Var2.showDialog(bfVar);
                                return;
                            }
                            return;
                        }
                        if (ku1Var2.g3 == null && ku1Var2.f1 != null && ku1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(ku1Var2.getParentActivity());
                            ku1Var2.g3 = frameLayout;
                            ku1Var2.f1.addView(frameLayout, f2i.o(-1, 48));
                            ku1Var2.f1.i(11, ku1Var2.g3);
                            ku1Var2.f1.h(ku1Var2.g3);
                            TextView textView5 = new TextView(ku1Var2.getParentActivity());
                            ku1Var2.i3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            fwe.X(ku1Var2.i3, eve.Qe, ku1Var2.getResourceProvider());
                            ku1Var2.i3.setTypeface(pm.o());
                            ku1Var2.i3.setSingleLine(true);
                            TextView textView6 = ku1Var2.i3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            ku1Var2.i3.setMaxLines(1);
                            ku1Var2.g3.addView(ku1Var2.i3, f2i.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(ku1Var2.getParentActivity());
                            ku1Var2.j3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            fwe.X(ku1Var2.j3, eve.Re, ku1Var2.getResourceProvider());
                            ku1Var2.j3.setSingleLine(true);
                            ku1Var2.j3.setEllipsize(truncateAt);
                            ku1Var2.j3.setMaxLines(1);
                            ku1Var2.g3.addView(ku1Var2.j3, f2i.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = ku1Var2.g3;
                        if (frameLayout2 == null || (kz1Var = ku1Var2.f1) == null) {
                            return;
                        }
                        kz1Var.j(frameLayout2, true, true);
                        ku1Var2.i3.setText(str5);
                        ku1Var2.j3.setText(lw3.m(str7.replace('\n', ' '), ku1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                        qp1 qp1Var = ku1Var2.h3;
                        if (qp1Var != null) {
                            pm.r(qp1Var);
                        }
                        qp1 qp1Var2 = new qp1(ku1Var2, (byte) 0);
                        ku1Var2.h3 = qp1Var2;
                        pm.i3(qp1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ o5a(u6a u6aVar, String str, List list, boolean z, n57 n57Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ku1 ku1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, yyb yybVar, boolean z2) {
        this.b = u6aVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = n57Var;
        this.c = keyboardButtonProto;
        this.f = ku1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = yybVar;
        this.k = z2;
    }

    public /* synthetic */ o5a(u6a u6aVar, TLMethod tLMethod, n57 n57Var, String str, k6a k6aVar, boolean z, k6a k6aVar2, Object obj, HashMap hashMap, boolean z2, a9c a9cVar) {
        this.b = u6aVar;
        this.c = tLMethod;
        this.d = n57Var;
        this.e = str;
        this.f = k6aVar;
        this.g = z;
        this.h = k6aVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = a9cVar;
    }
}
