// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pj1 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj1(Object obj, Object obj2, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                pj1 pj1Var = new pj1((qj1) obj2, bz2Var, (byte) 0);
                pj1Var.c = obj;
                return pj1Var;
            case 1:
                pj1 pj1Var2 = new pj1((qj1) obj2, bz2Var, (byte) 1);
                pj1Var2.c = obj;
                return pj1Var2;
            case 2:
                pj1 pj1Var3 = new pj1((sba) obj2, bz2Var, (byte) 2);
                pj1Var3.c = obj;
                return pj1Var3;
            case 3:
                pj1 pj1Var4 = new pj1((List) obj2, bz2Var, (byte) 3);
                pj1Var4.c = obj;
                return pj1Var4;
            case 4:
                return new pj1((ov4) this.c, (o83) obj2, bz2Var, (byte) 4);
            case 5:
                pj1 pj1Var5 = new pj1((sa3) obj2, bz2Var, (byte) 5);
                pj1Var5.c = obj;
                return pj1Var5;
            case 6:
                return new pj1((nz5) this.c, (av4) obj2, bz2Var, (byte) 6);
            case 7:
                pj1 pj1Var6 = new pj1((ah9) obj2, bz2Var, (byte) 7);
                pj1Var6.c = obj;
                return pj1Var6;
            default:
                pj1 pj1Var7 = new pj1((rp4) obj2, bz2Var, (byte) 8);
                pj1Var7.c = obj;
                return pj1Var7;
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                return ((pj1) create((ov8) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 1:
                return ((pj1) create((rp4) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 2:
                return ((pj1) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 3:
                return ((pj1) create((v93) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 4:
                return ((pj1) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 5:
                return ((pj1) create((z77) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 6:
                return ((pj1) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 7:
                return ((pj1) create((JSONObject) obj, (bz2) obj2)).invokeSuspend(chcVar);
            default:
                return ((pj1) create(obj, (bz2) obj2)).invokeSuspend(chcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0253, code lost:
    
        if (r0 == r6) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0260, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x025e, code lost:
    
        if (r0 != r6) goto L147;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARN: Type inference failed for: r7v0, types: [bz2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object il9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = chc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        xz2 xz2Var = xz2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                        return obj2;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                ov8 ov8Var = (ov8) this.c;
                qj1 qj1Var = (qj1) obj3;
                this.b = true;
                switch (qj1Var.d) {
                    case 0:
                        invoke = ((ea3) qj1Var.e).invoke(ov8Var, this);
                        break;
                    default:
                        invoke = ((qp4) qj1Var.e).j(new ifa(ov8Var), this);
                        if (invoke != xz2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == xz2Var ? xz2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i6f.b(obj);
                        return obj2;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                rp4 rp4Var = (rp4) this.c;
                this.b = true;
                Object j = ((qp4) ((qj1) obj3).e).j(rp4Var, this);
                if (j != xz2Var) {
                    j = obj2;
                }
                return j == xz2Var ? xz2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        i6f.b(obj);
                        sba sbaVar = (sba) obj3;
                        this.b = true;
                        if (sbaVar.a(this, obj2) == xz2Var) {
                            return xz2Var;
                        }
                    } else {
                        if (!z3) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i6f.b(obj);
                    }
                    il9Var = obj2;
                } catch (Throwable th) {
                    il9Var = new il9(th);
                }
                if (il9Var instanceof il9) {
                    obj2 = new uk1(jl9.a(il9Var));
                }
                return new wk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    i6f.b(obj);
                    v93 v93Var = (v93) this.c;
                    this.b = true;
                    return kp6.c.P((List) obj3, v93Var, this) == xz2Var ? xz2Var : obj2;
                }
                if (z4) {
                    i6f.b(obj);
                    return obj2;
                }
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        i6f.b(obj);
                        return obj;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                ov4 ov4Var = (ov4) this.c;
                Object obj4 = ((o83) obj3).b;
                this.b = true;
                Object invoke2 = ov4Var.invoke(obj4, this);
                return invoke2 == xz2Var ? xz2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    i6f.b(obj);
                    z77 z77Var = (z77) this.c;
                    this.b = true;
                    return ((sa3) obj3).d(z77Var, this) == xz2Var ? xz2Var : obj2;
                }
                if (z6) {
                    i6f.b(obj);
                    return obj2;
                }
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                nz5 nz5Var = (nz5) this.c;
                ThreadLocal threadLocal = nz5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i6f.b(obj);
                        a = obj;
                        return (ko7) a;
                    }
                    i6f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (dw5.a(obj5, bool3)) {
                        fpb.c("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    tq8 tq8Var = nz5Var.c;
                    aa3 aa3Var = new aa3((av4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = tq8Var.a(new sq8(aa3Var, num3, b2), this);
                    if (a == xz2Var) {
                        return xz2Var;
                    }
                    return (ko7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                ah9 ah9Var = (ah9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        i6f.b(obj);
                        return obj2;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                JSONObject jSONObject = (JSONObject) this.c;
                Log.d("FirebaseSessions", "Fetched settings: " + jSONObject);
                if (jSONObject.has("app_quality")) {
                    Object obj6 = jSONObject.get("app_quality");
                    obj6.getClass();
                    JSONObject jSONObject2 = (JSONObject) obj6;
                    try {
                        bool2 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            d2 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                            try {
                                num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                                try {
                                    if (jSONObject2.has("cache_duration")) {
                                        num4 = (Integer) jSONObject2.get("cache_duration");
                                    }
                                } catch (JSONException e) {
                                    e = e;
                                    l2e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    cja cjaVar = ah9Var.e;
                                    if (num3 == 0) {
                                    }
                                    ah9Var.a.getClass();
                                    qga qgaVar = new qga(bool, d, num, new Integer(r4), new Long(mzb.a().c));
                                    this.b = true;
                                    if (cjaVar.c(qgaVar, this) != xz2Var) {
                                    }
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                num2 = null;
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            num2 = null;
                            d2 = null;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        num2 = null;
                        d2 = null;
                        bool2 = null;
                    }
                    num = num2;
                    d = d2;
                    bool = bool2;
                    num3 = num4;
                } else {
                    bool = null;
                    d = null;
                    num = null;
                }
                cja cjaVar2 = ah9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : ah9.g;
                ah9Var.a.getClass();
                qga qgaVar2 = new qga(bool, d, num, new Integer(intValue), new Long(mzb.a().c));
                this.b = true;
                return cjaVar2.c(qgaVar2, this) != xz2Var ? xz2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    i6f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((rp4) obj3).c(obj7, this) == xz2Var ? xz2Var : obj2;
                }
                if (z9) {
                    i6f.b(obj);
                    return obj2;
                }
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj1(Object obj, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.d = obj;
    }
}
