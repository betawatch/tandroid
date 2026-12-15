// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rn0 {
    public volatile boolean a;
    public volatile boolean b;

    public final boolean a() {
        if (!this.a) {
            synchronized (this) {
                if (!this.a) {
                    SharedPreferences sharedPreferences = ila.a;
                    sharedPreferences.contains("round_video_composition");
                    this.b = sharedPreferences.getBoolean("round_video_composition", true);
                    this.a = true;
                }
            }
        }
        return this.b;
    }
}
