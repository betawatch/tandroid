// default package

import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataSettingsActivity b;

    public /* synthetic */ gc3(DataSettingsActivity dataSettingsActivity, byte b) {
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
                    dataSettingsActivity.A0(r9 == true ? 1 : 0);
                    break;
                }
                break;
            default:
                da1.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                gc3 gc3Var = new gc3(dataSettingsActivity2, b2);
                cn.h3(gc3Var, 100L);
                da1.k0(new vpc((Object) dataSettingsActivity2, (Object) gc3Var, System.currentTimeMillis(), (byte) 1));
                break;
        }
    }
}
