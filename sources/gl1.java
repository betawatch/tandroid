// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gl1 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl1(Object obj, Object obj2, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gl1 gl1Var = new gl1((hl1) obj2, o13Var, (byte) 0);
                gl1Var.c = obj;
                return gl1Var;
            case 1:
                gl1 gl1Var2 = new gl1((hl1) obj2, o13Var, (byte) 1);
                gl1Var2.c = obj;
                return gl1Var2;
            case 2:
                gl1 gl1Var3 = new gl1((tla) obj2, o13Var, (byte) 2);
                gl1Var3.c = obj;
                return gl1Var3;
            case 3:
                gl1 gl1Var4 = new gl1((List) obj2, o13Var, (byte) 3);
                gl1Var4.c = obj;
                return gl1Var4;
            case 4:
                return new gl1((j15) this.c, (gb3) obj2, o13Var, (byte) 4);
            case 5:
                gl1 gl1Var5 = new gl1((kd3) obj2, o13Var, (byte) 5);
                gl1Var5.c = obj;
                return gl1Var5;
            case 6:
                return new gl1((t76) this.c, (v05) obj2, o13Var, (byte) 6);
            case 7:
                gl1 gl1Var6 = new gl1((lq9) obj2, o13Var, (byte) 7);
                gl1Var6.c = obj;
                return gl1Var6;
            default:
                gl1 gl1Var7 = new gl1((cv4) obj2, o13Var, (byte) 8);
                gl1Var7.c = obj;
                return gl1Var7;
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        switch (b) {
            case 0:
                return ((gl1) create((t49) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 1:
                return ((gl1) create((cv4) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 2:
                return ((gl1) create((j23) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 3:
                return ((gl1) create((nc3) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 4:
                return ((gl1) create((j23) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 5:
                return ((gl1) create((yf7) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 6:
                return ((gl1) create((j23) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 7:
                return ((gl1) create((JSONObject) obj, (o13) obj2)).invokeSuspend(fceVar);
            default:
                return ((gl1) create(obj, (o13) obj2)).invokeSuspend(fceVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [o13] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object pu9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = fce.a;
        Object obj3 = this.d;
        byte b2 = 1;
        k23 k23Var = k23.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        c4h.b(obj);
                        return obj2;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
                t49 t49Var = (t49) this.c;
                hl1 hl1Var = (hl1) obj3;
                this.b = true;
                switch (hl1Var.d) {
                    case 0:
                        invoke = ((wc3) hl1Var.e).invoke(t49Var, this);
                        break;
                    default:
                        invoke = ((bv4) hl1Var.e).f(new kpa(t49Var), this);
                        if (invoke != k23Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == k23Var ? k23Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c4h.b(obj);
                        return obj2;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
                cv4 cv4Var = (cv4) this.c;
                this.b = true;
                Object f = ((bv4) ((hl1) obj3).e).f(cv4Var, this);
                if (f != k23Var) {
                    f = obj2;
                }
                return f == k23Var ? k23Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        c4h.b(obj);
                        tla tlaVar = (tla) obj3;
                        this.b = true;
                        if (tlaVar.a(this, obj2) == k23Var) {
                            return k23Var;
                        }
                    } else {
                        if (!z3) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c4h.b(obj);
                    }
                    pu9Var = obj2;
                } catch (Throwable th) {
                    pu9Var = new pu9(th);
                }
                if (pu9Var instanceof pu9) {
                    obj2 = new mm1(qu9.a(pu9Var));
                }
                return new om1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    c4h.b(obj);
                    nc3 nc3Var = (nc3) this.c;
                    this.b = true;
                    return c28.a.m((List) obj3, nc3Var, this) == k23Var ? k23Var : obj2;
                }
                if (z4) {
                    c4h.b(obj);
                    return obj2;
                }
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        c4h.b(obj);
                        return obj;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
                j15 j15Var = (j15) this.c;
                Object obj4 = ((gb3) obj3).b;
                this.b = true;
                Object invoke2 = j15Var.invoke(obj4, this);
                return invoke2 == k23Var ? k23Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    c4h.b(obj);
                    yf7 yf7Var = (yf7) this.c;
                    this.b = true;
                    return ((kd3) obj3).d(yf7Var, this) == k23Var ? k23Var : obj2;
                }
                if (z6) {
                    c4h.b(obj);
                    return obj2;
                }
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                t76 t76Var = (t76) this.c;
                ThreadLocal threadLocal = t76Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c4h.b(obj);
                        a = obj;
                        return (yw7) a;
                    }
                    c4h.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (g46.a(obj5, bool3)) {
                        ujd.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    vz8 vz8Var = t76Var.c;
                    sc3 sc3Var = new sc3((v05) obj3, num3, (byte) 2);
                    this.b = true;
                    a = vz8Var.a(new uz8(sc3Var, num3, b2), this);
                    if (a == k23Var) {
                        return k23Var;
                    }
                    return (yw7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                lq9 lq9Var = (lq9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        c4h.b(obj);
                        return obj2;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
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
                                    o0g.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    nta ntaVar = lq9Var.e;
                                    if (num3 == 0) {
                                    }
                                    lq9Var.a.getClass();
                                    ara araVar = new ara(bool, d, num, new Integer(r4), new Long(eud.a().c));
                                    this.b = true;
                                    if (ntaVar.c(araVar, this) != k23Var) {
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
                nta ntaVar2 = lq9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : lq9.g;
                lq9Var.a.getClass();
                ara araVar2 = new ara(bool, d, num, new Integer(intValue), new Long(eud.a().c));
                this.b = true;
                return ntaVar2.c(araVar2, this) != k23Var ? k23Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    c4h.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((cv4) obj3).c(obj7, this) == k23Var ? k23Var : obj2;
                }
                if (z9) {
                    c4h.b(obj);
                    return obj2;
                }
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl1(Object obj, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.d = obj;
    }
}
