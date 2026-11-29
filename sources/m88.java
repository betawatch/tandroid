// default package

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r88 b;

    public /* synthetic */ m88(r88 r88Var, byte b) {
        this.a = b;
        this.b = r88Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        r88 r88Var = this.b;
        switch (b) {
            case 0:
                x88 x88Var = r88Var.x;
                y8b y8bVar = x88Var.E1.b;
                if (y8bVar != null) {
                    y8bVar.a();
                    x88Var.h1();
                }
                r88 r88Var2 = x88Var.j1;
                if (r88Var2 != null) {
                    r88Var2.a();
                    break;
                }
                break;
            case 1:
                x88 x88Var2 = r88Var.x;
                x88Var2.u0();
                r88 r88Var3 = x88Var2.j1;
                if (r88Var3 != null) {
                    r88Var3.a();
                    break;
                }
                break;
            case 2:
                r88Var.x.t3.b();
                break;
            case 3:
                x88 x88Var3 = r88Var.x;
                iu6.d0(x88Var3.s2).R1(x88Var3.r1);
                x88Var3.I1.l0(x88Var3.r1, true, false);
                r88 r88Var4 = x88Var3.j1;
                if (r88Var4 != null) {
                    r88Var4.a();
                    break;
                }
                break;
            case 4:
                x88 x88Var4 = r88Var.x;
                x88Var4.a1(x88Var4.r1);
                r88 r88Var5 = x88Var4.j1;
                if (r88Var5 != null) {
                    r88Var5.a();
                    break;
                }
                break;
            case 5:
                x88 x88Var5 = r88Var.x;
                x88Var5.a1(x88Var5.r1);
                r88 r88Var6 = x88Var5.j1;
                if (r88Var6 != null) {
                    r88Var6.a();
                    break;
                }
                break;
            case 6:
                x88 x88Var6 = r88Var.x;
                x88Var6.M0();
                r88 r88Var7 = x88Var6.j1;
                if (r88Var7 != null) {
                    r88Var7.a();
                    break;
                }
                break;
            case 7:
                x88 x88Var7 = r88Var.x;
                hm.g(x88Var7.E1.b());
                x88Var7.I0();
                r88 r88Var8 = x88Var7.j1;
                if (r88Var8 != null) {
                    r88Var8.a();
                    break;
                }
                break;
            case 8:
                x88 x88Var8 = r88Var.x;
                x88Var8.T0(false);
                r88 r88Var9 = x88Var8.j1;
                if (r88Var9 != null) {
                    r88Var9.a();
                    break;
                }
                break;
            case 9:
                x88 x88Var9 = r88Var.x;
                w88 w88Var = x88Var9.E1;
                w88Var.a.translated = false;
                l9b l9bVar = ye7.t1(x88Var9.s2).P1().k;
                TL_stories.StoryItem storyItem = w88Var.a;
                l9bVar.k(storyItem.dialogId, storyItem);
                x88Var9.f0();
                x88Var9.c1(false);
                r88 r88Var10 = x88Var9.j1;
                if (r88Var10 != null) {
                    r88Var10.a();
                    break;
                }
                break;
            case 10:
                x88 x88Var10 = r88Var.x;
                w88 w88Var2 = x88Var10.E1;
                w88Var2.a.translated = true;
                x88Var10.f0();
                s88 s88Var = x88Var10.G1;
                if (s88Var != null) {
                    lfb lfbVar = ((cfb) s88Var).d;
                    lfbVar.Z0 = true;
                    lfbVar.U();
                }
                l9b l9bVar2 = ye7.t1(x88Var10.s2).P1().k;
                TL_stories.StoryItem storyItem2 = w88Var2.a;
                l9bVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                i88 i88Var = new i88(r88Var, (byte) 0);
                b8c b8cVar = ye7.t1(x88Var10.s2).j4;
                TL_stories.StoryItem storyItem3 = w88Var2.a;
                ju juVar = new ju(i88Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = b8cVar.K;
                if (storyItem3 != null) {
                    z7c z7cVar = new z7c();
                    String H0 = s6c.H0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, H0)) {
                        juVar.run();
                    } else if (hashSet.contains(z7cVar)) {
                        juVar.run();
                    } else {
                        hashSet.add(z7cVar);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = b8c.D(H0);
                        b8cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new mo0((Object) b8cVar, (Object) storyItem3, (Object) H0, (Object) z7cVar, (Object) juVar, (Object) tL_textWithEntities, (byte) 5));
                    }
                }
                x88Var10.c1(false);
                x88Var10.X2 = true;
                x88Var10.A0.E(true);
                r88 r88Var11 = x88Var10.j1;
                if (r88Var11 != null) {
                    r88Var11.a();
                    break;
                }
                break;
            case 11:
                x88 x88Var11 = r88Var.x;
                x88Var11.M0();
                r88 r88Var12 = x88Var11.j1;
                if (r88Var12 != null) {
                    r88Var12.a();
                    break;
                }
                break;
            case 12:
                x88 x88Var12 = r88Var.x;
                hm.g(x88Var12.E1.b());
                x88Var12.I0();
                r88 r88Var13 = x88Var12.j1;
                if (r88Var13 != null) {
                    r88Var13.a();
                    break;
                }
                break;
            case 13:
                x88 x88Var13 = r88Var.x;
                x88Var13.T0(false);
                r88 r88Var14 = x88Var13.j1;
                if (r88Var14 != null) {
                    r88Var14.a();
                    break;
                }
                break;
            case 14:
                wb6 wb6Var = wb6.N;
                if (wb6Var != null) {
                    wb6Var.H();
                }
                r88 r88Var15 = r88Var.x.j1;
                if (r88Var15 != null) {
                    r88Var15.a();
                    break;
                }
                break;
            default:
                r88Var.x.u3.b();
                break;
        }
    }
}
