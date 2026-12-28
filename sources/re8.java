// default package

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class re8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we8 b;

    public /* synthetic */ re8(we8 we8Var, byte b) {
        this.a = b;
        this.b = we8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        we8 we8Var = this.b;
        switch (b) {
            case 0:
                bf8 bf8Var = we8Var.x;
                ceb cebVar = bf8Var.s1.b;
                if (cebVar != null) {
                    cebVar.a();
                    bf8Var.b1();
                }
                we8 we8Var2 = bf8Var.X0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    break;
                }
                break;
            case 1:
                bf8 bf8Var2 = we8Var.x;
                bf8Var2.o0();
                we8 we8Var3 = bf8Var2.X0;
                if (we8Var3 != null) {
                    we8Var3.a();
                    break;
                }
                break;
            case 2:
                we8Var.x.h3.b();
                break;
            case 3:
                bf8 bf8Var3 = we8Var.x;
                sy6.e0(bf8Var3.g2).S1(bf8Var3.f1);
                bf8Var3.w1.l0(bf8Var3.f1, true, false);
                we8 we8Var4 = bf8Var3.X0;
                if (we8Var4 != null) {
                    we8Var4.a();
                    break;
                }
                break;
            case 4:
                bf8 bf8Var4 = we8Var.x;
                bf8Var4.U0(bf8Var4.f1);
                we8 we8Var5 = bf8Var4.X0;
                if (we8Var5 != null) {
                    we8Var5.a();
                    break;
                }
                break;
            case 5:
                bf8 bf8Var5 = we8Var.x;
                bf8Var5.U0(bf8Var5.f1);
                we8 we8Var6 = bf8Var5.X0;
                if (we8Var6 != null) {
                    we8Var6.a();
                    break;
                }
                break;
            case 6:
                bf8 bf8Var6 = we8Var.x;
                bf8Var6.G0();
                we8 we8Var7 = bf8Var6.X0;
                if (we8Var7 != null) {
                    we8Var7.a();
                    break;
                }
                break;
            case 7:
                bf8 bf8Var7 = we8Var.x;
                nm.g(bf8Var7.s1.b());
                bf8Var7.C0();
                we8 we8Var8 = bf8Var7.X0;
                if (we8Var8 != null) {
                    we8Var8.a();
                    break;
                }
                break;
            case 8:
                bf8 bf8Var8 = we8Var.x;
                bf8Var8.N0(false);
                we8 we8Var9 = bf8Var8.X0;
                if (we8Var9 != null) {
                    we8Var9.a();
                    break;
                }
                break;
            case 9:
                bf8 bf8Var9 = we8Var.x;
                af8 af8Var = bf8Var9.s1;
                af8Var.a.translated = false;
                peb pebVar = gj7.w1(bf8Var9.g2).S1().k;
                TL_stories.StoryItem storyItem = af8Var.a;
                pebVar.k(storyItem.dialogId, storyItem);
                bf8Var9.Z();
                bf8Var9.W0(false);
                we8 we8Var10 = bf8Var9.X0;
                if (we8Var10 != null) {
                    we8Var10.a();
                    break;
                }
                break;
            case 10:
                bf8 bf8Var10 = we8Var.x;
                af8 af8Var2 = bf8Var10.s1;
                af8Var2.a.translated = true;
                bf8Var10.Z();
                xe8 xe8Var = bf8Var10.u1;
                if (xe8Var != null) {
                    qkb qkbVar = ((hkb) xe8Var).d;
                    qkbVar.c1 = true;
                    qkbVar.U();
                }
                peb pebVar2 = gj7.w1(bf8Var10.g2).S1().k;
                TL_stories.StoryItem storyItem2 = af8Var2.a;
                pebVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                ne8 ne8Var = new ne8(we8Var, (byte) 0);
                i0f i0fVar = gj7.w1(bf8Var10.g2).o4;
                TL_stories.StoryItem storyItem3 = af8Var2.a;
                tu tuVar = new tu(ne8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = i0fVar.P;
                if (storyItem3 != null) {
                    g0f g0fVar = new g0f();
                    String D0 = yye.D0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, D0)) {
                        tuVar.run();
                    } else if (hashSet.contains(g0fVar)) {
                        tuVar.run();
                    } else {
                        hashSet.add(g0fVar);
                        c4e c4eVar = new c4e();
                        c4eVar.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        c4eVar.text.add(tL_textWithEntities);
                        c4eVar.to_lang = i0f.F(D0);
                        i0fVar.getConnectionsManager().sendRequest(c4eVar, new ip0((Object) i0fVar, (Object) storyItem3, (Object) D0, (Object) g0fVar, (Object) tuVar, (Object) tL_textWithEntities, (byte) 7));
                    }
                }
                bf8Var10.W0(false);
                bf8Var10.L2 = true;
                bf8Var10.o0.E(true);
                we8 we8Var11 = bf8Var10.X0;
                if (we8Var11 != null) {
                    we8Var11.a();
                    break;
                }
                break;
            case 11:
                bf8 bf8Var11 = we8Var.x;
                bf8Var11.G0();
                we8 we8Var12 = bf8Var11.X0;
                if (we8Var12 != null) {
                    we8Var12.a();
                    break;
                }
                break;
            case 12:
                bf8 bf8Var12 = we8Var.x;
                nm.g(bf8Var12.s1.b());
                bf8Var12.C0();
                we8 we8Var13 = bf8Var12.X0;
                if (we8Var13 != null) {
                    we8Var13.a();
                    break;
                }
                break;
            case 13:
                bf8 bf8Var13 = we8Var.x;
                bf8Var13.N0(false);
                we8 we8Var14 = bf8Var13.X0;
                if (we8Var14 != null) {
                    we8Var14.a();
                    break;
                }
                break;
            case 14:
                sg6 sg6Var = sg6.Q;
                if (sg6Var != null) {
                    sg6Var.H();
                }
                we8 we8Var15 = we8Var.x.X0;
                if (we8Var15 != null) {
                    we8Var15.a();
                    break;
                }
                break;
            default:
                we8Var.x.i3.b();
                break;
        }
    }
}
