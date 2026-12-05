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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dya(Object obj, byte b) {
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
                ((mya) obj).dismiss();
                break;
            case 1:
                ((vza) obj).run();
                break;
            case 2:
                ((vza) obj).run();
                break;
            case 3:
                i1b i1bVar = (i1b) obj;
                new i6b(i1bVar.b, i1bVar.g).show();
                break;
            case 4:
                ((b2b) obj).dismiss();
                break;
            case 5:
                ((v4b) obj).run();
                break;
            case 6:
                if (((g6b) ((bs0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    Q.showAsSheet(new t6b(), zg0Var);
                    break;
                }
                break;
            case 7:
                ((m9b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new mr8(Q2, 14, false));
                    break;
                }
                break;
            case 8:
                ((gab) obj).b.getImageReceiver().w0(false);
                break;
            case 9:
                pl.f3((ax9) obj, 100L);
                break;
            case 10:
                xab xabVar = (xab) obj;
                TextView textView = xabVar.F;
                TextView textView2 = xabVar.E;
                dr8 dr8Var = xabVar.G;
                if (dr8Var.getVisibility() != 0 || !dr8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    dr8Var.performClick();
                    break;
                }
                break;
            case 11:
                gcb gcbVar = (gcb) obj;
                LongSparseArray longSparseArray = gcbVar.n;
                hb4 hb4Var = (hb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = hb4Var.getStickerSet();
                if (stickerSet != null && gcbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (hb4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        gcbVar.e.a.h(hb4Var.getStickerSet());
                        break;
                    } else {
                        gcbVar.F(stickerSet, hb4Var);
                        break;
                    }
                }
                break;
            case 12:
                ((ufb) obj).onBackPressed();
                break;
            case 13:
                dgb dgbVar = (dgb) obj;
                dgbVar.onClick(dgbVar.b);
                break;
            case 14:
                rgb rgbVar = (rgb) ((i58) obj).h;
                if (rgbVar != null) {
                    rgbVar.run();
                    break;
                }
                break;
            case 15:
                djb djbVar = (djb) obj;
                djbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new njb(djbVar, b2)).start();
                break;
            case 16:
                ((bpb) obj).dismiss();
                break;
            case 17:
                cwb cwbVar = (cwb) obj;
                tla.C0 = !tla.C0;
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putBoolean("compactMode", tla.C0);
                edit.apply();
                lvb.j(false, false);
                cwbVar.c.setChecked(tla.C0);
                fyb fybVar = cwbVar.a;
                for (ld2 ld2Var : fybVar.getCells()) {
                    ld2Var.getMessageObject().S1 = false;
                    ld2Var.J1();
                    ld2Var.requestLayout();
                }
                fybVar.invalidate();
                rt7.e().k(rt7.E4, new Object[0]);
                break;
            case 18:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                pl.G3(f0Var);
                break;
            case 19:
                ((y0c) obj).b(true);
                break;
            case 20:
                ((y0c) ((zn0) obj).c).b(true);
                break;
            case 21:
                o4c o4cVar = (o4c) obj;
                ArrayList arrayList = o4cVar.f;
                HashSet hashSet = o4cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = o4cVar.getMessagesController().X1(Long.valueOf(o4cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        o4cVar.getMessagesController().b4(chat2, false);
                        o4cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    o4cVar.finishFragment();
                    break;
                }
                break;
            case 22:
                ((d5c) obj).b.getImageReceiver().w0(false);
                break;
            case 23:
                ((dbc) obj).dismiss();
                break;
            case 24:
                bw1 bw1Var = ((at1) obj).E;
                if (bw1Var.getUserConfig().p() || ((chat = bw1Var.e) != null && chat.autotranslation)) {
                    bw1Var.getMessagesController().l4.L(bw1Var.a(), !r8.B(r0));
                } else {
                    i = ((e) bw1Var).currentAccount;
                    kh7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + bw1Var.a(), 14).commit();
                    bw1Var.showDialog(new mr8((e) bw1Var, 13, false));
                }
                bw1Var.Ad(true);
                break;
            case 25:
                l11.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 26:
                ((nxc) obj).dismiss();
                break;
            case 27:
                vzc vzcVar = (vzc) obj;
                if (!vzcVar.y && vzcVar.r && !vzcVar.h.b()) {
                    vzcVar.h.setProgress(0.0f);
                    vzcVar.h.d();
                    break;
                }
                break;
            case 28:
                ((h1d) obj).b(!r7.E);
                break;
            default:
                s1d s1dVar = ((w1d) obj).c;
                s1dVar.requestFocus();
                pl.G3(s1dVar);
                break;
        }
    }
}
