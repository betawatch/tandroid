// default package

import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataSettingsActivity b;

    public /* synthetic */ n73(DataSettingsActivity dataSettingsActivity, byte b) {
        this.a = b;
        this.b = dataSettingsActivity;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [boolean] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r9;
        byte b = this.a;
        DataSettingsActivity dataSettingsActivity = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                dataSettingsActivity.getMediaDataController().H(true);
                break;
            case 1:
                dataSettingsActivity.a0 = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.z0(r9 == true ? 1 : 0);
                    break;
                }
                break;
            default:
                h81.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                n73 n73Var = new n73(dataSettingsActivity2, b2);
                pm.i3(n73Var, 100L);
                h81.k0(new qbf((Object) dataSettingsActivity2, (Object) n73Var, System.currentTimeMillis(), (byte) 1));
                break;
        }
    }
}
