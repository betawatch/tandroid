// default package

import j$.util.Base64;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class td {
    public final int a;
    public long c;
    public boolean d;
    public boolean e;
    public final ArrayList b = new ArrayList();
    public int f = -1;
    public long g = 0;

    public td(int i) {
        this.a = i;
    }

    public final void a() {
        this.g = 0L;
        if (this.d) {
            b();
        }
    }

    public final void b() {
        ArrayList arrayList = this.b;
        boolean z = this.e;
        int i = this.a;
        if (!z) {
            this.e = true;
            try {
                String string = rd7.w1(i).d4.getString("ai_styles", null);
                if (string != null) {
                    SerializedData serializedData = new SerializedData(Base64.getDecoder().decode(string));
                    egd a = egd.a(serializedData, serializedData.readInt32(true), true);
                    if (a instanceof fgd) {
                        this.c = ((fgd) a).hash;
                        arrayList.clear();
                        arrayList.addAll(((fgd) a).tones);
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        if (this.f >= 0 || System.currentTimeMillis() - this.g < 1800000) {
            return;
        }
        h0e h0eVar = new h0e();
        h0eVar.hash = this.c;
        this.f = ConnectionsManager.getInstance(i).sendRequestTyped(h0eVar, new mc((byte) 0), new d(this, (byte) 9));
    }

    public final void c() {
        jq7.f(this.a).k(jq7.f4, this);
    }

    public final void d() {
        fgd fgdVar = new fgd();
        fgdVar.hash = this.c;
        fgdVar.tones.addAll(this.b);
        SerializedData serializedData = new SerializedData(fgdVar.getObjectSize());
        fgdVar.serializeToStream(serializedData);
        rd7.w1(this.a).d4.edit().putString("ai_styles", Base64.getEncoder().encodeToString(serializedData.toByteArray())).apply();
    }
}
