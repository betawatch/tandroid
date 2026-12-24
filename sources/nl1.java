// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nl1 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nl1(Object obj, Object obj2, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                nl1 nl1Var = new nl1((ol1) obj2, x13Var, (byte) 0);
                nl1Var.c = obj;
                return nl1Var;
            case 1:
                nl1 nl1Var2 = new nl1((ol1) obj2, x13Var, (byte) 1);
                nl1Var2.c = obj;
                return nl1Var2;
            case 2:
                nl1 nl1Var3 = new nl1((bna) obj2, x13Var, (byte) 2);
                nl1Var3.c = obj;
                return nl1Var3;
            case 3:
                nl1 nl1Var4 = new nl1((List) obj2, x13Var, (byte) 3);
                nl1Var4.c = obj;
                return nl1Var4;
            case 4:
                return new nl1((q15) this.c, (pb3) obj2, x13Var, (byte) 4);
            case 5:
                nl1 nl1Var5 = new nl1((td3) obj2, x13Var, (byte) 5);
                nl1Var5.c = obj;
                return nl1Var5;
            case 6:
                return new nl1((d86) this.c, (c15) obj2, x13Var, (byte) 6);
            case 7:
                nl1 nl1Var6 = new nl1((qr9) obj2, x13Var, (byte) 7);
                nl1Var6.c = obj;
                return nl1Var6;
            default:
                nl1 nl1Var7 = new nl1((jv4) obj2, x13Var, (byte) 8);
                nl1Var7.c = obj;
                return nl1Var7;
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((nl1) create((x59) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 1:
                return ((nl1) create((jv4) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 2:
                return ((nl1) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 3:
                return ((nl1) create((wc3) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 4:
                return ((nl1) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 5:
                return ((nl1) create((vg7) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 6:
                return ((nl1) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 7:
                return ((nl1) create((JSONObject) obj, (x13) obj2)).invokeSuspend(nucVar);
            default:
                return ((nl1) create(obj, (x13) obj2)).invokeSuspend(nucVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [x13] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object tv9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = nuc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        t23 t23Var = t23.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                        return obj2;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                x59 x59Var = (x59) this.c;
                ol1 ol1Var = (ol1) obj3;
                this.b = true;
                switch (ol1Var.d) {
                    case 0:
                        invoke = ((fd3) ol1Var.e).invoke(x59Var, this);
                        break;
                    default:
                        invoke = ((iv4) ol1Var.e).e(new rqa(x59Var), this);
                        if (invoke != t23Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == t23Var ? t23Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jmf.b(obj);
                        return obj2;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                jv4 jv4Var = (jv4) this.c;
                this.b = true;
                Object e = ((iv4) ((ol1) obj3).e).e(jv4Var, this);
                if (e != t23Var) {
                    e = obj2;
                }
                return e == t23Var ? t23Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        jmf.b(obj);
                        bna bnaVar = (bna) obj3;
                        this.b = true;
                        if (bnaVar.a(this, obj2) == t23Var) {
                            return t23Var;
                        }
                    } else {
                        if (!z3) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jmf.b(obj);
                    }
                    tv9Var = obj2;
                } catch (Throwable th) {
                    tv9Var = new tv9(th);
                }
                if (tv9Var instanceof tv9) {
                    obj2 = new tm1(uv9.a(tv9Var));
                }
                return new vm1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    jmf.b(obj);
                    wc3 wc3Var = (wc3) this.c;
                    this.b = true;
                    return ux6.c.p((List) obj3, wc3Var, this) == t23Var ? t23Var : obj2;
                }
                if (z4) {
                    jmf.b(obj);
                    return obj2;
                }
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                q15 q15Var = (q15) this.c;
                Object obj4 = ((pb3) obj3).b;
                this.b = true;
                Object invoke2 = q15Var.invoke(obj4, this);
                return invoke2 == t23Var ? t23Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    jmf.b(obj);
                    vg7 vg7Var = (vg7) this.c;
                    this.b = true;
                    return ((td3) obj3).d(vg7Var, this) == t23Var ? t23Var : obj2;
                }
                if (z6) {
                    jmf.b(obj);
                    return obj2;
                }
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                d86 d86Var = (d86) this.c;
                ThreadLocal threadLocal = d86Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jmf.b(obj);
                        a = obj;
                        return (qx7) a;
                    }
                    jmf.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (q46.a(obj5, bool3)) {
                        w5c.h("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    y09 y09Var = d86Var.c;
                    bd3 bd3Var = new bd3((c15) obj3, num3, (byte) 2);
                    this.b = true;
                    a = y09Var.a(new x09(bd3Var, num3, b2), this);
                    if (a == t23Var) {
                        return t23Var;
                    }
                    return (qx7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                qr9 qr9Var = (qr9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        jmf.b(obj);
                        return obj2;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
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
                                } catch (JSONException e2) {
                                    e = e2;
                                    rie.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    vua vuaVar = qr9Var.e;
                                    if (num3 == 0) {
                                    }
                                    qr9Var.a.getClass();
                                    hsa hsaVar = new hsa(bool, d, num, new Integer(r4), new Long(ncc.a().c));
                                    this.b = true;
                                    if (vuaVar.c(hsaVar, this) != t23Var) {
                                    }
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                num2 = null;
                            }
                        } catch (JSONException e4) {
                            e = e4;
                            num2 = null;
                            d2 = null;
                        }
                    } catch (JSONException e5) {
                        e = e5;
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
                vua vuaVar2 = qr9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : qr9.g;
                qr9Var.a.getClass();
                hsa hsaVar2 = new hsa(bool, d, num, new Integer(intValue), new Long(ncc.a().c));
                this.b = true;
                return vuaVar2.c(hsaVar2, this) != t23Var ? t23Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    jmf.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((jv4) obj3).c(obj7, this) == t23Var ? t23Var : obj2;
                }
                if (z9) {
                    jmf.b(obj);
                    return obj2;
                }
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nl1(Object obj, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.d = obj;
    }
}
