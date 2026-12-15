// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pra implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bfa) obj).run();
                break;
            case 1:
                xsa xsaVar = (xsa) obj;
                if (xsaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    vsa vsaVar = xsaVar.d;
                    int i2 = xsaVar.c[intValue];
                    db7 db7Var = xsaVar.b[intValue];
                    zk4 zk4Var = ((xk4) ((pd3) vsaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
                    zk4Var.e(i2, xsaVar, db7Var, intValue);
                    break;
                }
                break;
            case 2:
                hva hvaVar = (hva) obj;
                if (!hvaVar.y.f && hvaVar.E.f) {
                    if (hvaVar.x.f) {
                        eva evaVar = hvaVar.a;
                        int i3 = hvaVar.b;
                        d6 d6Var = evaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else if (hvaVar.c == gva.b) {
                        bm.D3(4.0f, hvaVar, null);
                        break;
                    }
                }
                break;
            case 3:
                ((a1b) obj).dismiss();
                break;
            case 4:
                ((TableRow) obj).performClick();
                break;
            case 5:
                ((e2b) obj).run();
                break;
            case 6:
                ((e2b) obj).run();
                break;
            case 7:
                z3b z3bVar = (z3b) obj;
                new c9b(z3bVar.b, z3bVar.g).show();
                break;
            case 8:
                ((t4b) obj).dismiss();
                break;
            case 9:
                ((n7b) obj).run();
                break;
            case 10:
                if (((a9b) ((ms0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new m9b(), kh0Var);
                    break;
                }
                break;
            case 11:
                ((ecb) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new ut8(Q2, 14, false));
                    break;
                }
                break;
            case 12:
                ((zcb) obj).b.getImageReceiver().w0(false);
                break;
            case 13:
                bm.g3((du9) obj, 100L);
                break;
            case 14:
                qdb qdbVar = (qdb) obj;
                TextView textView = qdbVar.F;
                TextView textView2 = qdbVar.E;
                lt8 lt8Var = qdbVar.G;
                if (lt8Var.getVisibility() != 0 || !lt8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    lt8Var.performClick();
                    break;
                }
                break;
            case 15:
                afb afbVar = (afb) obj;
                LongSparseArray longSparseArray = afbVar.n;
                fc4 fc4Var = (fc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = fc4Var.getStickerSet();
                if (stickerSet != null && afbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (fc4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        afbVar.e.a.h(fc4Var.getStickerSet());
                        break;
                    } else {
                        afbVar.F(stickerSet, fc4Var);
                        break;
                    }
                }
                break;
            case 16:
                ((rib) obj).onBackPressed();
                break;
            case 17:
                ajb ajbVar = (ajb) obj;
                ajbVar.onClick(ajbVar.b);
                break;
            case 18:
                ojb ojbVar = (ojb) ((r78) obj).h;
                if (ojbVar != null) {
                    ojbVar.run();
                    break;
                }
                break;
            case 19:
                bmb bmbVar = (bmb) obj;
                bmbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new lmb(bmbVar, b2)).start();
                break;
            case 20:
                ((asb) obj).dismiss();
                break;
            case 21:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                bm.H3(f0Var);
                break;
            case 22:
                ((w3c) obj).b(true);
                break;
            case 23:
                ((w3c) ((ko0) obj).c).b(true);
                break;
            case 24:
                n7c n7cVar = (n7c) obj;
                ArrayList arrayList = n7cVar.f;
                HashSet hashSet = n7cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = n7cVar.getMessagesController().X1(Long.valueOf(n7cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        n7cVar.getMessagesController().b4(chat2, false);
                        n7cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    n7cVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((c8c) obj).b.getImageReceiver().w0(false);
                break;
            case 26:
                ((bec) obj).dismiss();
                break;
            case 27:
                gw1 gw1Var = ((it1) obj).E;
                if (gw1Var.getUserConfig().p() || ((chat = gw1Var.e) != null && chat.autotranslation)) {
                    gw1Var.getMessagesController().l4.L(gw1Var.a(), !r8.B(r0));
                } else {
                    i = ((e) gw1Var).currentAccount;
                    oj7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + gw1Var.a(), 14).commit();
                    gw1Var.showDialog(new ut8((e) gw1Var, 13, false));
                }
                gw1Var.Ad(true);
                break;
            case 28:
                v11.w((Activity) obj, "https://fragment.com/", false);
                break;
            default:
                ((k0d) obj).dismiss();
                break;
        }
    }
}
