// default package

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class pd8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud8 b;

    public /* synthetic */ pd8(ud8 ud8Var, byte b) {
        this.a = b;
        this.b = ud8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ud8 ud8Var = this.b;
        switch (b) {
            case 0:
                zd8 zd8Var = ud8Var.x;
                leb lebVar = zd8Var.o1.b;
                if (lebVar != null) {
                    lebVar.a();
                    zd8Var.b1();
                }
                ud8 ud8Var2 = zd8Var.T0;
                if (ud8Var2 != null) {
                    ud8Var2.a();
                    break;
                }
                break;
            case 1:
                zd8 zd8Var2 = ud8Var.x;
                zd8Var2.o0();
                ud8 ud8Var3 = zd8Var2.T0;
                if (ud8Var3 != null) {
                    ud8Var3.a();
                    break;
                }
                break;
            case 2:
                ud8Var.x.d3.b();
                break;
            case 3:
                zd8 zd8Var3 = ud8Var.x;
                rx6.d0(zd8Var3.c2).R1(zd8Var3.b1);
                zd8Var3.s1.l0(zd8Var3.b1, true, false);
                ud8 ud8Var4 = zd8Var3.T0;
                if (ud8Var4 != null) {
                    ud8Var4.a();
                    break;
                }
                break;
            case 4:
                zd8 zd8Var4 = ud8Var.x;
                zd8Var4.U0(zd8Var4.b1);
                ud8 ud8Var5 = zd8Var4.T0;
                if (ud8Var5 != null) {
                    ud8Var5.a();
                    break;
                }
                break;
            case 5:
                zd8 zd8Var5 = ud8Var.x;
                zd8Var5.U0(zd8Var5.b1);
                ud8 ud8Var6 = zd8Var5.T0;
                if (ud8Var6 != null) {
                    ud8Var6.a();
                    break;
                }
                break;
            case 6:
                zd8 zd8Var6 = ud8Var.x;
                zd8Var6.G0();
                ud8 ud8Var7 = zd8Var6.T0;
                if (ud8Var7 != null) {
                    ud8Var7.a();
                    break;
                }
                break;
            case 7:
                zd8 zd8Var7 = ud8Var.x;
                am.g(zd8Var7.o1.b());
                zd8Var7.C0();
                ud8 ud8Var8 = zd8Var7.T0;
                if (ud8Var8 != null) {
                    ud8Var8.a();
                    break;
                }
                break;
            case 8:
                zd8 zd8Var8 = ud8Var.x;
                zd8Var8.N0(false);
                ud8 ud8Var9 = zd8Var8.T0;
                if (ud8Var9 != null) {
                    ud8Var9.a();
                    break;
                }
                break;
            case 9:
                zd8 zd8Var9 = ud8Var.x;
                yd8 yd8Var = zd8Var9.o1;
                yd8Var.a.translated = false;
                xeb xebVar = li7.s1(zd8Var9.c2).O1().k;
                TL_stories.StoryItem storyItem = yd8Var.a;
                xebVar.k(storyItem.dialogId, storyItem);
                zd8Var9.Z();
                zd8Var9.W0(false);
                ud8 ud8Var10 = zd8Var9.T0;
                if (ud8Var10 != null) {
                    ud8Var10.a();
                    break;
                }
                break;
            case 10:
                zd8 zd8Var10 = ud8Var.x;
                yd8 yd8Var2 = zd8Var10.o1;
                yd8Var2.a.translated = true;
                zd8Var10.Z();
                vd8 vd8Var = zd8Var10.q1;
                if (vd8Var != null) {
                    ukb ukbVar = ((lkb) vd8Var).d;
                    ukbVar.Z0 = true;
                    ukbVar.U();
                }
                xeb xebVar2 = li7.s1(zd8Var10.c2).O1().k;
                TL_stories.StoryItem storyItem2 = yd8Var2.a;
                xebVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                kd8 kd8Var = new kd8(ud8Var, (byte) 0);
                hdc hdcVar = li7.s1(zd8Var10.c2).l4;
                TL_stories.StoryItem storyItem3 = yd8Var2.a;
                gu guVar = new gu(kd8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = hdcVar.L;
                if (storyItem3 != null) {
                    fdc fdcVar = new fdc();
                    String C0 = xbc.C0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, C0)) {
                        guVar.run();
                    } else if (hashSet.contains(fdcVar)) {
                        guVar.run();
                    } else {
                        hashSet.add(fdcVar);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = hdc.E(C0);
                        hdcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new vo0((Object) hdcVar, (Object) storyItem3, (Object) C0, (Object) fdcVar, (Object) guVar, (Object) tL_textWithEntities, (byte) 6));
                    }
                }
                zd8Var10.W0(false);
                zd8Var10.H2 = true;
                zd8Var10.k0.E(true);
                ud8 ud8Var11 = zd8Var10.T0;
                if (ud8Var11 != null) {
                    ud8Var11.a();
                    break;
                }
                break;
            case 11:
                zd8 zd8Var11 = ud8Var.x;
                zd8Var11.G0();
                ud8 ud8Var12 = zd8Var11.T0;
                if (ud8Var12 != null) {
                    ud8Var12.a();
                    break;
                }
                break;
            case 12:
                zd8 zd8Var12 = ud8Var.x;
                am.g(zd8Var12.o1.b());
                zd8Var12.C0();
                ud8 ud8Var13 = zd8Var12.T0;
                if (ud8Var13 != null) {
                    ud8Var13.a();
                    break;
                }
                break;
            case 13:
                zd8 zd8Var13 = ud8Var.x;
                zd8Var13.N0(false);
                ud8 ud8Var14 = zd8Var13.T0;
                if (ud8Var14 != null) {
                    ud8Var14.a();
                    break;
                }
                break;
            case 14:
                rf6 rf6Var = rf6.N;
                if (rf6Var != null) {
                    rf6Var.H();
                }
                ud8 ud8Var15 = ud8Var.x.T0;
                if (ud8Var15 != null) {
                    ud8Var15.a();
                    break;
                }
                break;
            default:
                ud8Var.x.e3.b();
                break;
        }
    }
}
