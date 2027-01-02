// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv0 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw0 b;
    public final /* synthetic */ qw0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ fv0(sw0 sw0Var, qw0 qw0Var, String str, byte b) {
        this.a = b;
        this.b = sw0Var;
        this.c = qw0Var;
        this.d = str;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        int i;
        mj7 mj7Var;
        byte b = this.a;
        String str = this.d;
        qw0 qw0Var = this.c;
        sw0 sw0Var = this.b;
        switch (b) {
            case 0:
                bvb bvbVar = (bvb) obj2;
                mib mibVar = (mib) ovd.b((q7c) obj, mib.class);
                sw0 sw0Var2 = this.b;
                qw0 qw0Var2 = this.c;
                String str2 = this.d;
                if (mibVar == null) {
                    ave aveVar = sw0Var2.e;
                    if (bvbVar == null) {
                        new d41(sw0Var2, aveVar).g0("UNKNOWN_BUTTON", false);
                        sw0Var2.u(qw0Var2, "requested_chat_failed", sw0.x(str2, "req_id"));
                        break;
                    } else {
                        new d41(sw0Var2, aveVar).f0(bvbVar, false);
                        sw0Var2.u(qw0Var2, "requested_chat_failed", sw0.x(str2, "req_id"));
                        break;
                    }
                } else {
                    erc ercVar = mibVar.peer_type;
                    if (!(ercVar instanceof hrc)) {
                        if ((ercVar instanceof irc) && (i = mibVar.max_quantity) > 1) {
                            irc ircVar = (irc) ercVar;
                            boolean[] zArr = new boolean[1];
                            Boolean bool = ircVar.bot;
                            Boolean bool2 = ircVar.premium;
                            nv0 nv0Var = new nv0(sw0Var2, zArr, str2, mibVar, qw0Var2);
                            mj7 mj7Var2 = mj7.o2;
                            e R = LaunchActivity.R();
                            if (R == null) {
                                mj7Var = null;
                            } else {
                                mj7Var = mj7.o2;
                                if (mj7Var == null) {
                                    mj7 mj7Var3 = new mj7(R, i, bool, bool2, nv0Var);
                                    mj7Var3.show();
                                    mj7.o2 = mj7Var3;
                                    mj7Var = mj7Var3;
                                }
                            }
                            if (mj7Var != null) {
                                mj7Var.setOnDismissListener(new ov0(sw0Var2, zArr, qw0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle l = vd4.l(15, "onlySelect", "dialogsType", true);
                            l.putLong("requestPeerBotId", sw0Var2.b0.id);
                            try {
                                SerializedData serializedData = new SerializedData(mibVar.peer_type.getObjectSize());
                                mibVar.peer_type.serializeToStream(serializedData);
                                l.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            uv0 uv0Var = new uv0(sw0Var2, l, zArr2, qw0Var2);
                            uv0Var.H2 = new nv0(sw0Var2, zArr2, str2, mibVar, qw0Var2);
                            e T = LaunchActivity.T();
                            if (T != null) {
                                th0 th0Var = new th0();
                                th0Var.a = true;
                                T.showAsSheet(uv0Var, th0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = sw0Var2.getContext();
                        int i2 = sw0Var2.Q;
                        w8d w8dVar = sw0Var2.b0;
                        mv0 mv0Var = new mv0((Object) sw0Var2, (Object) qw0Var2, (Object) str2, (Object) mibVar, (byte) 0);
                        ave aveVar2 = sw0Var2.e;
                        brh.e(context, i2, w8dVar, (hrc) ercVar, false, mv0Var, aveVar2, new d41(sw0Var2, aveVar2));
                        break;
                    }
                }
                break;
            case 1:
                k8d k8dVar = (k8d) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (k8dVar == null) {
                    ave aveVar3 = sw0Var.e;
                    if (bvbVar2 == null) {
                        new d41(sw0Var, aveVar3).g0("UNKNOWN_BUTTON", false);
                        sw0Var.u(qw0Var, "requested_chat_failed", sw0.x(str, "req_id"));
                        break;
                    } else {
                        new d41(sw0Var, aveVar3).f0(bvbVar2, false);
                        sw0Var.u(qw0Var, "requested_chat_failed", sw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    rd7.w1(sw0Var.Q).d4(k8dVar, false);
                    sw0Var.u(qw0Var, "requested_chat_sent", sw0.x(str, "req_id"));
                    break;
                }
            default:
                k8d k8dVar2 = (k8d) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (k8dVar2 == null) {
                    ave aveVar4 = sw0Var.e;
                    if (bvbVar3 == null) {
                        new d41(sw0Var, aveVar4).g0("UNKNOWN_BUTTON", false);
                        sw0Var.u(qw0Var, "requested_chat_failed", sw0.x(str, "req_id"));
                        break;
                    } else {
                        new d41(sw0Var, aveVar4).f0(bvbVar3, false);
                        sw0Var.u(qw0Var, "requested_chat_failed", sw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    rd7.w1(sw0Var.Q).d4(k8dVar2, false);
                    sw0Var.u(qw0Var, "requested_chat_sent", sw0.x(str, "req_id"));
                    break;
                }
        }
    }
}
