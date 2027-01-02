// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q97 implements xjf {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ q97(int i, String str, boolean[] zArr, x55 x55Var, w8d w8dVar, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = x55Var;
        this.f = w8dVar;
        this.g = str2;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = 2;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                igb[] igbVarArr = (igb[]) this.e;
                w8d w8dVar = (w8d) this.f;
                int i = this.c;
                p97 p97Var = (p97) this.g;
                igb igbVar = (igb) obj;
                if (!zArr[0]) {
                    igbVarArr[0] = igbVar;
                    if (igbVar != null) {
                        p97Var.run();
                        break;
                    } else {
                        x8d c2 = rd7Var.c2(w8dVar.id);
                        if (c2 != null) {
                            igbVarArr[0] = c2.bot_info;
                            p97Var.run();
                            break;
                        } else if (!zArr[0]) {
                            rd7Var.i3(w8dVar, i, true, new rq6(zArr, igbVarArr, p97Var, b));
                            break;
                        }
                    }
                }
                break;
            case 1:
                rd7 rd7Var2 = (rd7) this.b;
                qnd qndVar = (qnd) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                jlb jlbVar = (jlb) this.f;
                uv7 uv7Var = (uv7) this.g;
                qnd qndVar2 = (qnd) obj;
                rd7Var2.getClass();
                if (qndVar2 != null) {
                    qndVar.missing_invitees.addAll(qndVar2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!qndVar.missing_invitees.isEmpty()) {
                        pm.h3(new ar6(rd7Var2, jlbVar, qndVar, b));
                    }
                    if (uv7Var != null) {
                        uv7Var.run();
                        break;
                    }
                }
                break;
            default:
                int i4 = this.c;
                String str = (String) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                x55 x55Var = (x55) this.e;
                w8d w8dVar2 = (w8d) this.f;
                String str2 = (String) this.g;
                if (!((Boolean) obj).booleanValue()) {
                    if (!zArr2[0] && x55Var.m) {
                        bjf.h(i4, str, w8dVar2.id);
                        ajf.j(ajf.k(), "WALLET_SEND_UNCERTAIN");
                        break;
                    } else {
                        bjf.a(i4, str);
                        b50.w(md6.a0(null, null, 2131750425, str2), ajf.k(), R.raw.error, 36);
                        break;
                    }
                } else {
                    bjf.g().edit().putBoolean(bjf.d(i4, str).concat("_accepted"), true).apply();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q97(rd7 rd7Var, qnd qndVar, int[] iArr, int i, jlb jlbVar, uv7 uv7Var) {
        this.b = rd7Var;
        this.d = qndVar;
        this.e = iArr;
        this.c = i;
        this.f = jlbVar;
        this.g = uv7Var;
    }

    public /* synthetic */ q97(rd7 rd7Var, boolean[] zArr, igb[] igbVarArr, w8d w8dVar, int i, p97 p97Var) {
        this.b = rd7Var;
        this.d = zArr;
        this.e = igbVarArr;
        this.f = w8dVar;
        this.c = i;
        this.g = p97Var;
    }
}
