// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class co0 {
    public volatile boolean a;
    public volatile boolean b;

    public final boolean a() {
        if (!this.a) {
            synchronized (this) {
                if (!this.a) {
                    SharedPreferences sharedPreferences = pfa.a;
                    sharedPreferences.contains("round_video_composition");
                    this.b = sharedPreferences.getBoolean("round_video_composition", true);
                    this.a = true;
                }
            }
        }
        return this.b;
    }
}
