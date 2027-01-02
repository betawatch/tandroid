// default package

import android.app.Activity;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class otf implements te, lx5 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ l5 c;
    public final /* synthetic */ jlb d;
    public final /* synthetic */ String e;
    public final /* synthetic */ w8d f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ e r;

    public /* synthetic */ otf(w8d w8dVar, jlb jlbVar, String str, boolean z, boolean z2, boolean z3, Activity activity, e eVar, l5 l5Var) {
        this.f = w8dVar;
        this.d = jlbVar;
        this.e = str;
        this.a = z;
        this.h = z2;
        this.n = z3;
        this.b = activity;
        this.r = eVar;
        this.c = l5Var;
    }

    @Override // lx5
    public final void a(r2c r2cVar, boolean z, boolean z2, boolean z3) {
        boolean z4 = this.a;
        Activity activity = this.b;
        l5 l5Var = this.c;
        jlb jlbVar = this.d;
        String str = this.e;
        if (z4 && z2) {
            vb5.O0((LaunchActivity) activity, l5Var, jlbVar, r2cVar, z, str);
            return;
        }
        w8d w8dVar = this.f;
        boolean z5 = this.h;
        boolean z6 = this.n;
        e eVar = this.r;
        if (z || str == null) {
            efi.b(w8dVar, jlbVar, str, r2cVar, z, z5, z6, z4, activity, eVar, l5Var, false, true, z3);
            return;
        }
        vtf vtfVar = new vtf(activity, jlbVar, w8dVar, jlbVar, str, r2cVar, z5, z6, z4, activity, eVar, l5Var, z3);
        if (eVar != null) {
            eVar.showDialog(vtfVar);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        final w8d w8dVar = this.f;
        final jlb jlbVar = this.d;
        final String str = this.e;
        final boolean z = this.a;
        final boolean z2 = this.h;
        final boolean z3 = this.n;
        final Activity activity = this.b;
        final e eVar = this.r;
        final l5 l5Var = this.c;
        if (sharedInstance != null) {
            VoIPService.getSharedInstance().hangUp(new Runnable() { // from class: ptf
                @Override // java.lang.Runnable
                public final void run() {
                    efi.a = 0L;
                    efi.b(w8d.this, jlbVar, str, null, false, z, z2, z3, activity, eVar, l5Var, true, true, false);
                }
            });
        } else {
            efi.b(w8dVar, jlbVar, str, null, false, z, z2, z3, activity, eVar, l5Var, true, true, false);
        }
    }

    public /* synthetic */ otf(boolean z, Activity activity, l5 l5Var, jlb jlbVar, String str, w8d w8dVar, boolean z2, boolean z3, e eVar) {
        this.a = z;
        this.b = activity;
        this.c = l5Var;
        this.d = jlbVar;
        this.e = str;
        this.f = w8dVar;
        this.h = z2;
        this.n = z3;
        this.r = eVar;
    }
}
