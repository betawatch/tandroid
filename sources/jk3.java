// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jk3 implements pg5 {
    public final /* synthetic */ bf a;
    public final /* synthetic */ jl3 b;

    public jk3(jl3 jl3Var, bf bfVar) {
        this.b = jl3Var;
        this.a = bfVar;
    }

    @Override // pg5
    public final void h(qg5 qg5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {qg5Var, null};
        final byte b3 = 0;
        yjf yjfVar = new yjf(this) { // from class: hk3
            public final /* synthetic */ jk3 b;

            {
                this.b = this;
            }

            @Override // yjf
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                jk3 jk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        jl3 jl3Var = jk3Var.b;
                        Boolean bool = jl3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", jl3Var.K.has_username.booleanValue());
                            ej1 ej1Var = new ej1(bundle);
                            ej1Var.x0 = new z82(runnable, (byte) 18);
                            jl3Var.presentFragment(ej1Var);
                            eVarArr2[1] = ej1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        jl3 jl3Var2 = jk3Var.b;
                        jl3Var2.w5(jl3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new jf3(jk3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        final byte b4 = 1;
        yjf yjfVar2 = new yjf(this) { // from class: hk3
            public final /* synthetic */ jk3 b;

            {
                this.b = this;
            }

            @Override // yjf
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                jk3 jk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        jl3 jl3Var = jk3Var.b;
                        Boolean bool = jl3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", jl3Var.K.has_username.booleanValue());
                            ej1 ej1Var = new ej1(bundle);
                            ej1Var.x0 = new z82(runnable, (byte) 18);
                            jl3Var.presentFragment(ej1Var);
                            eVarArr2[1] = ej1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        jl3 jl3Var2 = jk3Var.b;
                        jl3Var2.w5(jl3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new jf3(jk3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        bf bfVar = this.a;
        Utilities.v(0, yjfVar, yjfVar2, new qbf((Object) this, (Object) bfVar, j, (byte) 2), new yjf(this) { // from class: ik3
            public final /* synthetic */ jk3 b;

            {
                this.b = this;
            }

            @Override // yjf
            public final void a(Object obj) {
                byte b5 = b;
                jk3 jk3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        jl3 jl3Var = jk3Var.b;
                        if (jl3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            s8d b22 = jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L));
                            gg7 messagesController = jl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = jl3Var.K;
                            jqb jqbVar = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.i5(j, b22, jqbVar, null, false, jl3Var, bool == null || !bool.booleanValue(), true, null, runnable, new eg(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        jl3 jl3Var2 = jk3Var.b;
                        if (jl3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            gg7 messagesController2 = jl3Var2.getMessagesController();
                            long j2 = j;
                            jl3Var2.getMessagesController().i5(j2, zhf.h(jl3Var2.getAccountInstance().a).f(), ce2.w0(messagesController2.O0(Long.valueOf(j2)).admin_rights, jl3Var2.K.user_admin_rights), null, false, jl3Var2, false, true, null, runnable2, new eg(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new yjf(this) { // from class: ik3
            public final /* synthetic */ jk3 b;

            {
                this.b = this;
            }

            @Override // yjf
            public final void a(Object obj) {
                byte b5 = b2;
                jk3 jk3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        jl3 jl3Var = jk3Var.b;
                        if (jl3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            s8d b22 = jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L));
                            gg7 messagesController = jl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = jl3Var.K;
                            jqb jqbVar = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.i5(j, b22, jqbVar, null, false, jl3Var, bool == null || !bool.booleanValue(), true, null, runnable, new eg(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        jl3 jl3Var2 = jk3Var.b;
                        if (jl3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            gg7 messagesController2 = jl3Var2.getMessagesController();
                            long j2 = j;
                            jl3Var2.getMessagesController().i5(j2, zhf.h(jl3Var2.getAccountInstance().a).f(), ce2.w0(messagesController2.O0(Long.valueOf(j2)).admin_rights, jl3Var2.K.user_admin_rights), null, false, jl3Var2, false, true, null, runnable2, new eg(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new sbf((Object) this, (Object) bfVar, j, (Object) eVarArr, (byte) 3));
    }
}
