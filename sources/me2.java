// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class me2 extends c82 {
    public dta H0;

    @Override // c82, pl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // c82, pl1, am5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // c82, pl1
    public f57 getCurrentPosition() {
        return null;
    }

    @Override // pl1
    public s92 getItemType() {
        return s92.K;
    }

    @Override // c82, pl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // c82, pl1, am5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // c82
    public final q8 i0(n57 n57Var, boolean z) {
        dta dtaVar = this.H0;
        if (dtaVar == null) {
            dtaVar = new dta(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = dtaVar;
        }
        dtaVar.a(n57Var, !z);
        return this.H0;
    }

    @Override // c82, pl1
    public final void t(n57 n57Var, boolean z, boolean z2) {
        dta dtaVar;
        if (!z && (dtaVar = this.H0) != null) {
            dtaVar.a(null, false);
        }
        super.t(n57Var, z, z2);
    }
}
