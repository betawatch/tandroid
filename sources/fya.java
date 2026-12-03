// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fya(Object obj, byte b) {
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
                ((eya) obj).run();
                break;
            case 1:
                ((eya) obj).run();
                break;
            case 2:
                uza uzaVar = (uza) obj;
                new v4b(uzaVar.b, uzaVar.g).show();
                break;
            case 3:
                ((n0b) obj).dismiss();
                break;
            case 4:
                ((i3b) obj).run();
                break;
            case 5:
                if (((t4b) ((as0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    Q.showAsSheet(new e5b(), yg0Var);
                    break;
                }
                break;
            case 6:
                ((y7b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new cq8(Q2, 14, false));
                    break;
                }
                break;
            case 7:
                ((s8b) obj).b.getImageReceiver().w0(false);
                break;
            case 8:
                ol.e3((e1a) obj, 100L);
                break;
            case 9:
                j9b j9bVar = (j9b) obj;
                TextView textView = j9bVar.F;
                TextView textView2 = j9bVar.E;
                tp8 tp8Var = j9bVar.G;
                if (tp8Var.getVisibility() != 0 || !tp8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    tp8Var.performClick();
                    break;
                }
                break;
            case 10:
                tab tabVar = (tab) obj;
                LongSparseArray longSparseArray = tabVar.n;
                hb4 hb4Var = (hb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = hb4Var.getStickerSet();
                if (stickerSet != null && tabVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (hb4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        tabVar.e.a.h(hb4Var.getStickerSet());
                        break;
                    } else {
                        tabVar.F(stickerSet, hb4Var);
                        break;
                    }
                }
                break;
            case 11:
                ((eeb) obj).onBackPressed();
                break;
            case 12:
                oeb oebVar = (oeb) obj;
                oebVar.onClick(oebVar.b);
                break;
            case 13:
                cfb cfbVar = (cfb) ((y38) obj).h;
                if (cfbVar != null) {
                    cfbVar.run();
                    break;
                }
                break;
            case 14:
                phb phbVar = (phb) obj;
                phbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new zhb(phbVar, b2)).start();
                break;
            case 15:
                ((nnb) obj).dismiss();
                break;
            case 16:
                nub nubVar = (nub) obj;
                lka.C0 = !lka.C0;
                SharedPreferences.Editor edit = yg7.e1().edit();
                edit.putBoolean("compactMode", lka.C0);
                edit.apply();
                wtb.j(false, false);
                nubVar.c.setChecked(lka.C0);
                pwb pwbVar = nubVar.a;
                for (ld2 ld2Var : pwbVar.getCells()) {
                    ld2Var.getMessageObject().S1 = false;
                    ld2Var.J1();
                    ld2Var.requestLayout();
                }
                pwbVar.invalidate();
                ds7.e().k(ds7.C4, new Object[0]);
                break;
            case 17:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                ol.F3(f0Var);
                break;
            case 18:
                ((izb) obj).b(true);
                break;
            case 19:
                ((izb) ((yn0) obj).c).b(true);
                break;
            case 20:
                z2c z2cVar = (z2c) obj;
                ArrayList arrayList = z2cVar.f;
                HashSet hashSet = z2cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = z2cVar.getMessagesController().X1(Long.valueOf(z2cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        z2cVar.getMessagesController().Z3(chat2, false);
                        z2cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    z2cVar.finishFragment();
                    break;
                }
                break;
            case 21:
                ((o3c) obj).b.getImageReceiver().w0(false);
                break;
            case 22:
                ((o9c) obj).dismiss();
                break;
            case 23:
                bw1 bw1Var = ((at1) obj).E;
                if (bw1Var.getUserConfig().p() || ((chat = bw1Var.e) != null && chat.autotranslation)) {
                    bw1Var.getMessagesController().j4.K(bw1Var.a(), !r8.A(r0));
                } else {
                    i = ((e) bw1Var).currentAccount;
                    yg7.s1(i).X3.edit().putInt("dialog_show_translate_count" + bw1Var.a(), 14).commit();
                    bw1Var.showDialog(new cq8((e) bw1Var, 13, false));
                }
                bw1Var.zd(true);
                break;
            case 24:
                k11.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 25:
                ((vvc) obj).dismiss();
                break;
            case 26:
                eyc eycVar = (eyc) obj;
                if (!eycVar.y && eycVar.r && !eycVar.h.b()) {
                    eycVar.h.setProgress(0.0f);
                    eycVar.h.d();
                    break;
                }
                break;
            case 27:
                ((szc) obj).b(!r7.E);
                break;
            case 28:
                e0d e0dVar = ((i0d) obj).c;
                e0dVar.requestFocus();
                ol.F3(e0dVar);
                break;
            default:
                ((fvc) obj).run();
                break;
        }
    }
}
