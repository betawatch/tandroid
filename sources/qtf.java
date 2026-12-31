// default package

import android.app.Activity;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qtf implements te, nz5 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ l5 c;
    public final /* synthetic */ iqb d;
    public final /* synthetic */ String e;
    public final /* synthetic */ s8d f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ e r;

    public /* synthetic */ qtf(s8d s8dVar, iqb iqbVar, String str, boolean z, boolean z2, boolean z3, Activity activity, e eVar, l5 l5Var) {
        this.f = s8dVar;
        this.d = iqbVar;
        this.e = str;
        this.a = z;
        this.h = z2;
        this.n = z3;
        this.b = activity;
        this.r = eVar;
        this.c = l5Var;
    }

    @Override // nz5
    public final void a(h4c h4cVar, boolean z, boolean z2, boolean z3) {
        boolean z4 = this.a;
        Activity activity = this.b;
        l5 l5Var = this.c;
        iqb iqbVar = this.d;
        String str = this.e;
        if (z4 && z2) {
            rd5.O0((LaunchActivity) activity, l5Var, iqbVar, h4cVar, z, str);
            return;
        }
        s8d s8dVar = this.f;
        boolean z5 = this.h;
        boolean z6 = this.n;
        e eVar = this.r;
        if (z || str == null) {
            pei.b(s8dVar, iqbVar, str, h4cVar, z, z5, z6, z4, activity, eVar, l5Var, false, true, z3);
            return;
        }
        xtf xtfVar = new xtf(activity, iqbVar, s8dVar, iqbVar, str, h4cVar, z5, z6, z4, activity, eVar, l5Var, z3);
        if (eVar != null) {
            eVar.showDialog(xtfVar);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        final s8d s8dVar = this.f;
        final iqb iqbVar = this.d;
        final String str = this.e;
        final boolean z = this.a;
        final boolean z2 = this.h;
        final boolean z3 = this.n;
        final Activity activity = this.b;
        final e eVar = this.r;
        final l5 l5Var = this.c;
        if (sharedInstance != null) {
            VoIPService.getSharedInstance().hangUp(new Runnable() { // from class: rtf
                @Override // java.lang.Runnable
                public final void run() {
                    pei.a = 0L;
                    pei.b(s8d.this, iqbVar, str, null, false, z, z2, z3, activity, eVar, l5Var, true, true, false);
                }
            });
        } else {
            pei.b(s8dVar, iqbVar, str, null, false, z, z2, z3, activity, eVar, l5Var, true, true, false);
        }
    }

    public /* synthetic */ qtf(boolean z, Activity activity, l5 l5Var, iqb iqbVar, String str, s8d s8dVar, boolean z2, boolean z3, e eVar) {
        this.a = z;
        this.b = activity;
        this.c = l5Var;
        this.d = iqbVar;
        this.e = str;
        this.f = s8dVar;
        this.h = z2;
        this.n = z3;
        this.r = eVar;
    }
}
