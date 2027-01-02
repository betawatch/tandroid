// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qs8 extends hd2 {
    public final /* synthetic */ byte g1 = 1;
    public final /* synthetic */ boolean[] h1;
    public final /* synthetic */ Object i1;
    public final /* synthetic */ Object j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs8(nza nzaVar, long j, long j2, klb klbVar, mlb mlbVar, String str, boolean z, boolean[] zArr, tza tzaVar) {
        super(j, j2, klbVar, null, mlbVar, str, 0, true, z, null);
        this.j1 = nzaVar;
        this.h1 = zArr;
        this.i1 = tzaVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        byte b = this.g1;
        Object obj = this.j1;
        boolean[] zArr = this.h1;
        Object obj2 = this.i1;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (!z && z2 && zArr[0] && d41.a(profileActivity)) {
                    d41.C(((w8d) obj2).first_name, profileActivity).j();
                    break;
                }
                break;
            default:
                tza tzaVar = (tza) obj2;
                if (!z && z2 && zArr[0] && d41.a(tzaVar)) {
                    d41.C(((nza) obj).a.first_name, tzaVar).j();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs8(ProfileActivity profileActivity, long j, long j2, klb klbVar, mlb mlbVar, mlb mlbVar2, String str, int i, boolean[] zArr, w8d w8dVar) {
        super(j, j2, klbVar, mlbVar, mlbVar2, str, i, true, false, null);
        this.j1 = profileActivity;
        this.h1 = zArr;
        this.i1 = w8dVar;
    }
}
