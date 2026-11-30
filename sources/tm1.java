// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tm1(cv1 cv1Var, int i, int i2, CharacterStyle characterStyle, ec2 ec2Var) {
        this.d = cv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = ec2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        byte b2 = this.c;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj3;
                cv1Var.mc = i;
                cv1Var.nc = b2;
                cv1Var.oc = (CharacterStyle) obj2;
                ((ec2) obj).invalidate();
                break;
            default:
                rtc rtcVar = (rtc) obj;
                gl.d3(new nvb(obj3, (Object) new qtc(((Context) obj2).getApplicationContext(), i, b2, rtcVar), (Object) rtcVar, (byte) 28));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tm1(utc utcVar, Context context, int i, int i2, rtc rtcVar) {
        this.d = utcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = rtcVar;
    }
}
