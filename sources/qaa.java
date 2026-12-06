// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qaa {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qaa.class == obj.getClass()) {
                qaa qaaVar = (qaa) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(qaaVar.c)) || Objects.equals(this.c, qaaVar.c);
                if (this.a != qaaVar.a || this.b != qaaVar.b || !z) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), this.c);
    }
}
