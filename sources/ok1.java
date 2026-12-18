// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ok1 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ok1(Object obj, Object obj2, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ok1 ok1Var = new ok1((pk1) obj2, v03Var, (byte) 0);
                ok1Var.c = obj;
                return ok1Var;
            case 1:
                ok1 ok1Var2 = new ok1((pk1) obj2, v03Var, (byte) 1);
                ok1Var2.c = obj;
                return ok1Var2;
            case 2:
                ok1 ok1Var3 = new ok1((kla) obj2, v03Var, (byte) 2);
                ok1Var3.c = obj;
                return ok1Var3;
            case 3:
                ok1 ok1Var4 = new ok1((List) obj2, v03Var, (byte) 3);
                ok1Var4.c = obj;
                return ok1Var4;
            case 4:
                return new ok1((l05) this.c, (la3) obj2, v03Var, (byte) 4);
            case 5:
                ok1 ok1Var5 = new ok1((pc3) obj2, v03Var, (byte) 5);
                ok1Var5.c = obj;
                return ok1Var5;
            case 6:
                return new ok1((v66) this.c, (xz4) obj2, v03Var, (byte) 6);
            case 7:
                ok1 ok1Var6 = new ok1((yp9) obj2, v03Var, (byte) 7);
                ok1Var6.c = obj;
                return ok1Var6;
            default:
                ok1 ok1Var7 = new ok1((eu4) obj2, v03Var, (byte) 8);
                ok1Var7.c = obj;
                return ok1Var7;
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return ((ok1) create((i49) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 1:
                return ((ok1) create((eu4) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 2:
                return ((ok1) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 3:
                return ((ok1) create((sb3) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 4:
                return ((ok1) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 5:
                return ((ok1) create((if7) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 6:
                return ((ok1) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 7:
                return ((ok1) create((JSONObject) obj, (v03) obj2)).invokeSuspend(fscVar);
            default:
                return ((ok1) create(obj, (v03) obj2)).invokeSuspend(fscVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [v03] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object cu9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = fsc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        r13 r13Var = r13.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                        return obj2;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                i49 i49Var = (i49) this.c;
                pk1 pk1Var = (pk1) obj3;
                this.b = true;
                switch (pk1Var.d) {
                    case 0:
                        invoke = ((bc3) pk1Var.e).invoke(i49Var, this);
                        break;
                    default:
                        invoke = ((du4) pk1Var.e).d(new apa(i49Var), this);
                        if (invoke != r13Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == r13Var ? r13Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wjf.b(obj);
                        return obj2;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                eu4 eu4Var = (eu4) this.c;
                this.b = true;
                Object d3 = ((du4) ((pk1) obj3).e).d(eu4Var, this);
                if (d3 != r13Var) {
                    d3 = obj2;
                }
                return d3 == r13Var ? r13Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        wjf.b(obj);
                        kla klaVar = (kla) obj3;
                        this.b = true;
                        if (klaVar.a(this, obj2) == r13Var) {
                            return r13Var;
                        }
                    } else {
                        if (!z3) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wjf.b(obj);
                    }
                    cu9Var = obj2;
                } catch (Throwable th) {
                    cu9Var = new cu9(th);
                }
                if (cu9Var instanceof cu9) {
                    obj2 = new vl1(du9.a(cu9Var));
                }
                return new xl1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    wjf.b(obj);
                    sb3 sb3Var = (sb3) this.c;
                    this.b = true;
                    return jw6.c.l((List) obj3, sb3Var, this) == r13Var ? r13Var : obj2;
                }
                if (z4) {
                    wjf.b(obj);
                    return obj2;
                }
                wzb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        wjf.b(obj);
                        return obj;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                l05 l05Var = (l05) this.c;
                Object obj4 = ((la3) obj3).b;
                this.b = true;
                Object invoke2 = l05Var.invoke(obj4, this);
                return invoke2 == r13Var ? r13Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    wjf.b(obj);
                    if7 if7Var = (if7) this.c;
                    this.b = true;
                    return ((pc3) obj3).d(if7Var, this) == r13Var ? r13Var : obj2;
                }
                if (z6) {
                    wjf.b(obj);
                    return obj2;
                }
                wzb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                v66 v66Var = (v66) this.c;
                ThreadLocal threadLocal = v66Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wjf.b(obj);
                        a = obj;
                        return (fw7) a;
                    }
                    wjf.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (j36.a(obj5, bool3)) {
                        wzb.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    lz8 lz8Var = v66Var.c;
                    xb3 xb3Var = new xb3((xz4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = lz8Var.a(new kz8(xb3Var, num3, b2), this);
                    if (a == r13Var) {
                        return r13Var;
                    }
                    return (fw7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                yp9 yp9Var = (yp9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        wjf.b(obj);
                        return obj2;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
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
                                    bge.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    eta etaVar = yp9Var.e;
                                    if (num3 == 0) {
                                    }
                                    yp9Var.a.getClass();
                                    qqa qqaVar = new qqa(bool, d, num, new Integer(r4), new Long(lac.a().c));
                                    this.b = true;
                                    if (etaVar.c(qqaVar, this) != r13Var) {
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
                eta etaVar2 = yp9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : yp9.g;
                yp9Var.a.getClass();
                qqa qqaVar2 = new qqa(bool, d, num, new Integer(intValue), new Long(lac.a().c));
                this.b = true;
                return etaVar2.c(qqaVar2, this) != r13Var ? r13Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    wjf.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((eu4) obj3).c(obj7, this) == r13Var ? r13Var : obj2;
                }
                if (z9) {
                    wjf.b(obj);
                    return obj2;
                }
                wzb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ok1(Object obj, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.d = obj;
    }
}
