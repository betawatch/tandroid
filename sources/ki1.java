// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ki1 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ki1(Object obj, Object obj2, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ki1 ki1Var = new ki1((li1) obj2, ix2Var, (byte) 0);
                ki1Var.c = obj;
                return ki1Var;
            case 1:
                ki1 ki1Var2 = new ki1((li1) obj2, ix2Var, (byte) 1);
                ki1Var2.c = obj;
                return ki1Var2;
            case 2:
                ki1 ki1Var3 = new ki1((z6a) obj2, ix2Var, (byte) 2);
                ki1Var3.c = obj;
                return ki1Var3;
            case 3:
                ki1 ki1Var4 = new ki1((List) obj2, ix2Var, (byte) 3);
                ki1Var4.c = obj;
                return ki1Var4;
            case 4:
                return new ki1((ft4) this.c, (t63) obj2, ix2Var, (byte) 4);
            case 5:
                ki1 ki1Var5 = new ki1((x83) obj2, ix2Var, (byte) 5);
                ki1Var5.c = obj;
                return ki1Var5;
            case 6:
                return new ki1((bw5) this.c, (rs4) obj2, ix2Var, (byte) 6);
            case 7:
                ki1 ki1Var6 = new ki1((ic9) obj2, ix2Var, (byte) 7);
                ki1Var6.c = obj;
                return ki1Var6;
            default:
                ki1 ki1Var7 = new ki1((kn4) obj2, ix2Var, (byte) 8);
                ki1Var7.c = obj;
                return ki1Var7;
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return ((ki1) create((yq8) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 1:
                return ((ki1) create((kn4) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 2:
                return ((ki1) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 3:
                return ((ki1) create((a83) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 4:
                return ((ki1) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 5:
                return ((ki1) create((o47) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 6:
                return ((ki1) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 7:
                return ((ki1) create((JSONObject) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            default:
                return ((ki1) create(obj, (ix2) obj2)).invokeSuspend(xbcVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [ix2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object qg9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = xbc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        ey2 ey2Var = ey2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k0f.b(obj);
                        return obj2;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                yq8 yq8Var = (yq8) this.c;
                li1 li1Var = (li1) obj3;
                this.b = true;
                switch (li1Var.d) {
                    case 0:
                        invoke = ((j83) li1Var.e).invoke(yq8Var, this);
                        break;
                    default:
                        invoke = ((jn4) li1Var.e).k(new qaa(yq8Var), this);
                        if (invoke != ey2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == ey2Var ? ey2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k0f.b(obj);
                        return obj2;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                kn4 kn4Var = (kn4) this.c;
                this.b = true;
                Object k = ((jn4) ((li1) obj3).e).k(kn4Var, this);
                if (k != ey2Var) {
                    k = obj2;
                }
                return k == ey2Var ? ey2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        k0f.b(obj);
                        z6a z6aVar = (z6a) obj3;
                        this.b = true;
                        if (z6aVar.a(this, obj2) == ey2Var) {
                            return ey2Var;
                        }
                    } else {
                        if (!z3) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k0f.b(obj);
                    }
                    qg9Var = obj2;
                } catch (Throwable th) {
                    qg9Var = new qg9(th);
                }
                if (qg9Var instanceof qg9) {
                    obj2 = new pj1(rg9.a(qg9Var));
                }
                return new rj1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    k0f.b(obj);
                    a83 a83Var = (a83) this.c;
                    this.b = true;
                    return yl6.c.O((List) obj3, a83Var, this) == ey2Var ? ey2Var : obj2;
                }
                if (z4) {
                    k0f.b(obj);
                    return obj2;
                }
                wtb.i("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        k0f.b(obj);
                        return obj;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                ft4 ft4Var = (ft4) this.c;
                Object obj4 = ((t63) obj3).b;
                this.b = true;
                Object invoke2 = ft4Var.invoke(obj4, this);
                return invoke2 == ey2Var ? ey2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    k0f.b(obj);
                    o47 o47Var = (o47) this.c;
                    this.b = true;
                    return ((x83) obj3).d(o47Var, this) == ey2Var ? ey2Var : obj2;
                }
                if (z6) {
                    k0f.b(obj);
                    return obj2;
                }
                wtb.i("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                bw5 bw5Var = (bw5) this.c;
                ThreadLocal threadLocal = bw5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k0f.b(obj);
                        a = obj;
                        return (bl7) a;
                    }
                    k0f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (us5.a(obj5, bool3)) {
                        wtb.i("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    zl8 zl8Var = bw5Var.c;
                    f83 f83Var = new f83((rs4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = zl8Var.a(new yl8(f83Var, num3, b2), this);
                    if (a == ey2Var) {
                        return ey2Var;
                    }
                    return (bl7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                ic9 ic9Var = (ic9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        k0f.b(obj);
                        return obj2;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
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
                                    jwd.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    kea keaVar = ic9Var.e;
                                    if (num3 == 0) {
                                    }
                                    ic9Var.a.getClass();
                                    yba ybaVar = new yba(bool, d, num, new Integer(r4), new Long(iub.a().c));
                                    this.b = true;
                                    if (keaVar.c(ybaVar, this) != ey2Var) {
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
                kea keaVar2 = ic9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : ic9.g;
                ic9Var.a.getClass();
                yba ybaVar2 = new yba(bool, d, num, new Integer(intValue), new Long(iub.a().c));
                this.b = true;
                return keaVar2.c(ybaVar2, this) != ey2Var ? ey2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    k0f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((kn4) obj3).c(obj7, this) == ey2Var ? ey2Var : obj2;
                }
                if (z9) {
                    k0f.b(obj);
                    return obj2;
                }
                wtb.i("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ki1(Object obj, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.d = obj;
    }
}
