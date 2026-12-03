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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gya(Object obj, byte b) {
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
                ((fya) obj).run();
                break;
            case 1:
                ((fya) obj).run();
                break;
            case 2:
                vza vzaVar = (vza) obj;
                new w4b(vzaVar.b, vzaVar.g).show();
                break;
            case 3:
                ((o0b) obj).dismiss();
                break;
            case 4:
                ((j3b) obj).run();
                break;
            case 5:
                if (((u4b) ((as0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    Q.showAsSheet(new f5b(), yg0Var);
                    break;
                }
                break;
            case 6:
                ((z7b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new dq8(Q2, 14, false));
                    break;
                }
                break;
            case 7:
                ((t8b) obj).b.getImageReceiver().w0(false);
                break;
            case 8:
                ol.e3((f1a) obj, 100L);
                break;
            case 9:
                k9b k9bVar = (k9b) obj;
                TextView textView = k9bVar.F;
                TextView textView2 = k9bVar.E;
                up8 up8Var = k9bVar.G;
                if (up8Var.getVisibility() != 0 || !up8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    up8Var.performClick();
                    break;
                }
                break;
            case 10:
                uab uabVar = (uab) obj;
                LongSparseArray longSparseArray = uabVar.n;
                ib4 ib4Var = (ib4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ib4Var.getStickerSet();
                if (stickerSet != null && uabVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (ib4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        uabVar.e.a.h(ib4Var.getStickerSet());
                        break;
                    } else {
                        uabVar.F(stickerSet, ib4Var);
                        break;
                    }
                }
                break;
            case 11:
                ((feb) obj).onBackPressed();
                break;
            case 12:
                peb pebVar = (peb) obj;
                pebVar.onClick(pebVar.b);
                break;
            case 13:
                dfb dfbVar = (dfb) ((z38) obj).h;
                if (dfbVar != null) {
                    dfbVar.run();
                    break;
                }
                break;
            case 14:
                qhb qhbVar = (qhb) obj;
                qhbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new aib(qhbVar, b2)).start();
                break;
            case 15:
                ((onb) obj).dismiss();
                break;
            case 16:
                oub oubVar = (oub) obj;
                mka.C0 = !mka.C0;
                SharedPreferences.Editor edit = zg7.e1().edit();
                edit.putBoolean("compactMode", mka.C0);
                edit.apply();
                xtb.j(false, false);
                oubVar.c.setChecked(mka.C0);
                qwb qwbVar = oubVar.a;
                for (ld2 ld2Var : qwbVar.getCells()) {
                    ld2Var.getMessageObject().S1 = false;
                    ld2Var.J1();
                    ld2Var.requestLayout();
                }
                qwbVar.invalidate();
                es7.e().k(es7.C4, new Object[0]);
                break;
            case 17:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                ol.F3(f0Var);
                break;
            case 18:
                ((jzb) obj).b(true);
                break;
            case 19:
                ((jzb) ((yn0) obj).c).b(true);
                break;
            case 20:
                a3c a3cVar = (a3c) obj;
                ArrayList arrayList = a3cVar.f;
                HashSet hashSet = a3cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = a3cVar.getMessagesController().X1(Long.valueOf(a3cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        a3cVar.getMessagesController().Z3(chat2, false);
                        a3cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    a3cVar.finishFragment();
                    break;
                }
                break;
            case 21:
                ((p3c) obj).b.getImageReceiver().w0(false);
                break;
            case 22:
                ((p9c) obj).dismiss();
                break;
            case 23:
                bw1 bw1Var = ((at1) obj).E;
                if (bw1Var.getUserConfig().p() || ((chat = bw1Var.e) != null && chat.autotranslation)) {
                    bw1Var.getMessagesController().j4.K(bw1Var.a(), !r8.A(r0));
                } else {
                    i = ((e) bw1Var).currentAccount;
                    zg7.s1(i).X3.edit().putInt("dialog_show_translate_count" + bw1Var.a(), 14).commit();
                    bw1Var.showDialog(new dq8((e) bw1Var, 13, false));
                }
                bw1Var.zd(true);
                break;
            case 24:
                k11.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 25:
                ((wvc) obj).dismiss();
                break;
            case 26:
                fyc fycVar = (fyc) obj;
                if (!fycVar.y && fycVar.r && !fycVar.h.b()) {
                    fycVar.h.setProgress(0.0f);
                    fycVar.h.d();
                    break;
                }
                break;
            case 27:
                ((tzc) obj).b(!r7.E);
                break;
            case 28:
                f0d f0dVar = ((j0d) obj).c;
                f0dVar.requestFocus();
                ol.F3(f0dVar);
                break;
            default:
                ((gvc) obj).run();
                break;
        }
    }
}
