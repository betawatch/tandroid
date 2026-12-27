// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.g0;
import org.telegram.ui.Components.i0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nsa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nsa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                SessionsActivity sessionsActivity = ((osa) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        break;
                    } else {
                        id1.r0(sessionsActivity.getParentActivity(), 2, new lsa(sessionsActivity));
                        break;
                    }
                }
                break;
            case 1:
                kwa kwaVar = (kwa) ((x24) obj).w;
                ArrayList arrayList = kwaVar.s;
                if (!arrayList.isEmpty()) {
                    kwaVar.r = TextUtils.join(" ", arrayList).toString();
                    kwaVar.n = false;
                    kwaVar.d();
                    kwaVar.x = null;
                    if (kwaVar.b != 0) {
                        kwaVar.b = (byte) 0;
                        jwa jwaVar = kwaVar.L;
                        if (jwaVar != null) {
                            ((en3) jwaVar).g(0);
                            break;
                        }
                    }
                }
                break;
            case 2:
                e eVar = ((gza) obj).f.k1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).p();
                    break;
                }
                break;
            case 3:
                ((xia) obj).run();
                break;
            case 4:
                x0b x0bVar = (x0b) obj;
                if (x0bVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    v0b v0bVar = x0bVar.d;
                    int i = x0bVar.c[intValue];
                    hh7 hh7Var = x0bVar.b[intValue];
                    np4 np4Var = ((lp4) ((vv6) v0bVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = np4.w0;
                    np4Var.e(i, x0bVar, hh7Var, intValue);
                    break;
                }
                break;
            case 5:
                ((x2b) obj).i0();
                break;
            case 6:
                r3b r3bVar = (r3b) obj;
                if (!r3bVar.y.f && r3bVar.H.f) {
                    if (r3bVar.x.f) {
                        o3b o3bVar = r3bVar.a;
                        int i2 = r3bVar.b;
                        d6 d6Var = o3bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i2);
                            break;
                        }
                    } else if (r3bVar.c == q3b.b) {
                        an.F3(4.0f, r3bVar, null);
                        break;
                    }
                }
                break;
            case 7:
                ((j9b) obj).dismiss();
                break;
            case 8:
                ((TableRow) obj).performClick();
                break;
            case 9:
                ((sab) obj).run();
                break;
            case 10:
                ((sab) obj).run();
                break;
            case 11:
                mcb mcbVar = (mcb) obj;
                new nhb(mcbVar.b, mcbVar.g).show();
                break;
            case 12:
                ((fdb) obj).dismiss();
                break;
            case 13:
                ((agb) obj).run();
                break;
            case 14:
                if (((lhb) ((vt0) obj).d).e > 0 && (R = LaunchActivity.R()) != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    R.showAsSheet(new xhb(), ti0Var);
                    break;
                }
                break;
            case 15:
                ((pkb) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new w09(R2, 14, false));
                    break;
                }
                break;
            case 16:
                ((ilb) obj).b.getImageReceiver().v0(false);
                break;
            case 17:
                an.i3((xia) obj, 100L);
                break;
            case 18:
                amb ambVar = (amb) obj;
                TextView textView = ambVar.I;
                TextView textView2 = ambVar.H;
                n09 n09Var = ambVar.J;
                if (n09Var.getVisibility() != 0 || !n09Var.y.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    n09Var.performClick();
                    break;
                }
                break;
            case 19:
                jnb jnbVar = (jnb) obj;
                LongSparseArray longSparseArray = jnbVar.n;
                og4 og4Var = (og4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = og4Var.getStickerSet();
                if (stickerSet != null && jnbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (og4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        jnbVar.e.a.h(og4Var.getStickerSet());
                        break;
                    } else {
                        jnbVar.F(stickerSet, og4Var);
                        break;
                    }
                }
                break;
            case 20:
                ((frb) obj).onBackPressed();
                break;
            case 21:
                orb orbVar = (orb) obj;
                orbVar.onClick(orbVar.b);
                break;
            case 22:
                csb csbVar = (csb) ((qe8) obj).h;
                if (csbVar != null) {
                    csbVar.run();
                    break;
                }
                break;
            case 23:
                pub pubVar = (pub) obj;
                pubVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new zub(pubVar, b2)).start();
                break;
            case 24:
                ((yjd) obj).dismiss();
                break;
            case 25:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                an.J3(g0Var);
                break;
            case 26:
                ((bwd) obj).b(true);
                break;
            case 27:
                ((bwd) ((wp0) obj).c).b(true);
                break;
            case 28:
                rzd rzdVar = (rzd) obj;
                ArrayList arrayList2 = rzdVar.f;
                HashSet hashSet = rzdVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User b22 = rzdVar.getMessagesController().b2(Long.valueOf(rzdVar.getUserConfig().e()));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList2.get(i3)).id))) {
                            arrayList3.add((TLRPC.Chat) arrayList2.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i4);
                        rzdVar.getMessagesController().h4(chat, false);
                        rzdVar.getMessagesController().e0(chat.id, b22);
                    }
                    rzdVar.finishFragment();
                    break;
                }
                break;
            default:
                ((g0e) obj).b.getImageReceiver().v0(false);
                break;
        }
    }
}
