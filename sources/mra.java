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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mra implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mra(Object obj, byte b) {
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
                ((zea) obj).run();
                break;
            case 1:
                usa usaVar = (usa) obj;
                if (usaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    ssa ssaVar = usaVar.d;
                    int i2 = usaVar.c[intValue];
                    ab7 ab7Var = usaVar.b[intValue];
                    yk4 yk4Var = ((wk4) ((pd3) ssaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = yk4.t0;
                    yk4Var.e(i2, usaVar, ab7Var, intValue);
                    break;
                }
                break;
            case 2:
                eva evaVar = (eva) obj;
                if (!evaVar.y.f && evaVar.E.f) {
                    if (evaVar.x.f) {
                        bva bvaVar = evaVar.a;
                        int i3 = evaVar.b;
                        d6 d6Var = bvaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else if (evaVar.c == dva.b) {
                        bm.D3(4.0f, evaVar, null);
                        break;
                    }
                }
                break;
            case 3:
                ((x0b) obj).dismiss();
                break;
            case 4:
                ((TableRow) obj).performClick();
                break;
            case 5:
                ((b2b) obj).run();
                break;
            case 6:
                ((b2b) obj).run();
                break;
            case 7:
                w3b w3bVar = (w3b) obj;
                new z8b(w3bVar.b, w3bVar.g).show();
                break;
            case 8:
                ((q4b) obj).dismiss();
                break;
            case 9:
                ((k7b) obj).run();
                break;
            case 10:
                if (((w8b) ((ms0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new j9b(), kh0Var);
                    break;
                }
                break;
            case 11:
                ((bcb) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new rt8(Q2, 14, false));
                    break;
                }
                break;
            case 12:
                ((wcb) obj).b.getImageReceiver().w0(false);
                break;
            case 13:
                bm.g3((iv9) obj, 100L);
                break;
            case 14:
                ndb ndbVar = (ndb) obj;
                TextView textView = ndbVar.F;
                TextView textView2 = ndbVar.E;
                it8 it8Var = ndbVar.G;
                if (it8Var.getVisibility() != 0 || !it8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    it8Var.performClick();
                    break;
                }
                break;
            case 15:
                xeb xebVar = (xeb) obj;
                LongSparseArray longSparseArray = xebVar.n;
                ec4 ec4Var = (ec4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ec4Var.getStickerSet();
                if (stickerSet != null && xebVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (ec4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        xebVar.e.a.h(ec4Var.getStickerSet());
                        break;
                    } else {
                        xebVar.F(stickerSet, ec4Var);
                        break;
                    }
                }
                break;
            case 16:
                ((mib) obj).onBackPressed();
                break;
            case 17:
                vib vibVar = (vib) obj;
                vibVar.onClick(vibVar.b);
                break;
            case 18:
                jjb jjbVar = (jjb) ((o78) obj).h;
                if (jjbVar != null) {
                    jjbVar.run();
                    break;
                }
                break;
            case 19:
                wlb wlbVar = (wlb) obj;
                wlbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new gmb(wlbVar, b2)).start();
                break;
            case 20:
                ((trb) obj).dismiss();
                break;
            case 21:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                bm.H3(f0Var);
                break;
            case 22:
                ((s3c) obj).b(true);
                break;
            case 23:
                ((s3c) ((ko0) obj).c).b(true);
                break;
            case 24:
                j7c j7cVar = (j7c) obj;
                ArrayList arrayList = j7cVar.f;
                HashSet hashSet = j7cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = j7cVar.getMessagesController().X1(Long.valueOf(j7cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        j7cVar.getMessagesController().b4(chat2, false);
                        j7cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    j7cVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((y7c) obj).b.getImageReceiver().w0(false);
                break;
            case 26:
                ((xdc) obj).dismiss();
                break;
            case 27:
                gw1 gw1Var = ((it1) obj).E;
                if (gw1Var.getUserConfig().p() || ((chat = gw1Var.e) != null && chat.autotranslation)) {
                    gw1Var.getMessagesController().l4.L(gw1Var.a(), !r8.B(r0));
                } else {
                    i = ((e) gw1Var).currentAccount;
                    lj7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + gw1Var.a(), 14).commit();
                    gw1Var.showDialog(new rt8((e) gw1Var, 13, false));
                }
                gw1Var.Ad(true);
                break;
            case 28:
                v11.w((Activity) obj, "https://fragment.com/", false);
                break;
            default:
                ((g0d) obj).dismiss();
                break;
        }
    }
}
