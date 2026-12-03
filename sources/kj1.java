// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kj1 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj1(Object obj, Object obj2, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                kj1 kj1Var = new kj1((lj1) obj2, xy2Var, (byte) 0);
                kj1Var.c = obj;
                return kj1Var;
            case 1:
                kj1 kj1Var2 = new kj1((lj1) obj2, xy2Var, (byte) 1);
                kj1Var2.c = obj;
                return kj1Var2;
            case 2:
                kj1 kj1Var3 = new kj1((z9a) obj2, xy2Var, (byte) 2);
                kj1Var3.c = obj;
                return kj1Var3;
            case 3:
                kj1 kj1Var4 = new kj1((List) obj2, xy2Var, (byte) 3);
                kj1Var4.c = obj;
                return kj1Var4;
            case 4:
                return new kj1((bv4) this.c, (k83) obj2, xy2Var, (byte) 4);
            case 5:
                kj1 kj1Var5 = new kj1((oa3) obj2, xy2Var, (byte) 5);
                kj1Var5.c = obj;
                return kj1Var5;
            case 6:
                return new kj1((yy5) this.c, (nu4) obj2, xy2Var, (byte) 6);
            case 7:
                kj1 kj1Var6 = new kj1((kf9) obj2, xy2Var, (byte) 7);
                kj1Var6.c = obj;
                return kj1Var6;
            default:
                kj1 kj1Var7 = new kj1((hp4) obj2, xy2Var, (byte) 8);
                kj1Var7.c = obj;
                return kj1Var7;
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((kj1) create((bu8) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                return ((kj1) create((hp4) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 2:
                return ((kj1) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 3:
                return ((kj1) create((r93) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 4:
                return ((kj1) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 5:
                return ((kj1) create((j77) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 6:
                return ((kj1) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 7:
                return ((kj1) create((JSONObject) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((kj1) create(obj, (xy2) obj2)).invokeSuspend(gfcVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [xy2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object rj9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = gfc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        tz2 tz2Var = tz2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                        return obj2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                bu8 bu8Var = (bu8) this.c;
                lj1 lj1Var = (lj1) obj3;
                this.b = true;
                switch (lj1Var.d) {
                    case 0:
                        invoke = ((aa3) lj1Var.e).invoke(bu8Var, this);
                        break;
                    default:
                        invoke = ((gp4) lj1Var.e).k(new qda(bu8Var), this);
                        if (invoke != tz2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == tz2Var ? tz2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                hp4 hp4Var = (hp4) this.c;
                this.b = true;
                Object k = ((gp4) ((lj1) obj3).e).k(hp4Var, this);
                if (k != tz2Var) {
                    k = obj2;
                }
                return k == tz2Var ? tz2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        j4f.b(obj);
                        z9a z9aVar = (z9a) obj3;
                        this.b = true;
                        if (z9aVar.a(this, obj2) == tz2Var) {
                            return tz2Var;
                        }
                    } else {
                        if (!z3) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                    }
                    rj9Var = obj2;
                } catch (Throwable th) {
                    rj9Var = new rj9(th);
                }
                if (rj9Var instanceof rj9) {
                    obj2 = new pk1(sj9.a(rj9Var));
                }
                return new rk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    j4f.b(obj);
                    r93 r93Var = (r93) this.c;
                    this.b = true;
                    return uo6.c.P((List) obj3, r93Var, this) == tz2Var ? tz2Var : obj2;
                }
                if (z4) {
                    j4f.b(obj);
                    return obj2;
                }
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        j4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                bv4 bv4Var = (bv4) this.c;
                Object obj4 = ((k83) obj3).b;
                this.b = true;
                Object invoke2 = bv4Var.invoke(obj4, this);
                return invoke2 == tz2Var ? tz2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    j4f.b(obj);
                    j77 j77Var = (j77) this.c;
                    this.b = true;
                    return ((oa3) obj3).d(j77Var, this) == tz2Var ? tz2Var : obj2;
                }
                if (z6) {
                    j4f.b(obj);
                    return obj2;
                }
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                yy5 yy5Var = (yy5) this.c;
                ThreadLocal threadLocal = yy5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                        a = obj;
                        return (tn7) a;
                    }
                    j4f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (qv5.a(obj5, bool3)) {
                        knb.g("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    dp8 dp8Var = yy5Var.c;
                    w93 w93Var = new w93((nu4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = dp8Var.a(new cp8(w93Var, num3, b2), this);
                    if (a == tz2Var) {
                        return tz2Var;
                    }
                    return (tn7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                kf9 kf9Var = (kf9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        j4f.b(obj);
                        return obj2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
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
                                    q0e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    kha khaVar = kf9Var.e;
                                    if (num3 == 0) {
                                    }
                                    kf9Var.a.getClass();
                                    yea yeaVar = new yea(bool, d, num, new Integer(r4), new Long(oxb.a().c));
                                    this.b = true;
                                    if (khaVar.c(yeaVar, this) != tz2Var) {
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
                kha khaVar2 = kf9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : kf9.g;
                kf9Var.a.getClass();
                yea yeaVar2 = new yea(bool, d, num, new Integer(intValue), new Long(oxb.a().c));
                this.b = true;
                return khaVar2.c(yeaVar2, this) != tz2Var ? tz2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    j4f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((hp4) obj3).c(obj7, this) == tz2Var ? tz2Var : obj2;
                }
                if (z9) {
                    j4f.b(obj);
                    return obj2;
                }
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj1(Object obj, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.d = obj;
    }
}
