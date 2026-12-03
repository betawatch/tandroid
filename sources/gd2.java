// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gd2 {
    public final boolean a;
    public final ImageReceiver b;
    public final oc0 c;
    public final RectF d;
    public final t51 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public eg0 k;
    public int l;
    public ve6 m;
    public boolean n;
    public final float[] o;

    public gd2(ld2 ld2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(ld2Var);
        this.b = imageReceiver;
        this.c = new oc0((stb) null);
        this.d = new RectF();
        this.e = new t51(ld2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(ol.M(16.0f) / 2);
        if (ld2Var.O0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - ol.M(22.0f);
        this.j = ol.M(16.0f);
        StaticLayout X2 = ld2.X2(M, ld2.Nd, str);
        this.f = X2;
        if (X2 != null) {
            int M2 = ol.M(4.0f) + ld2.N1(X2);
            M -= M2;
            this.j = dn9.w(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            oc0 oc0Var = this.c;
            oc0Var.o(tLObject);
            imageReceiver.U(tLObject, oc0Var, null);
            M -= ol.M(21.0f);
            this.j = dn9.w(21.0f, this.f == null ? ol.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder P3 = ld2.P3(charSequence2);
        int i3 = i / 2;
        StaticLayout X22 = ld2.X2(M - (P3 == null ? 0 : ol.M(4.0f) + Math.min(i3, (int) Math.ceil(ld2.Od.measureText(P3, 0, P3.length())))), textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int M3 = ol.M(4.0f) + ld2.N1(X22);
            M -= M3;
            this.j = ((this.f != null || this.i) ? 0 : ol.M(6.0f)) + M3 + this.j;
        }
        StaticLayout X23 = M > ol.M(24.0f) ? ld2.X2(Math.min(i3, M), ld2.Od, P3) : null;
        this.h = X23;
        if (X23 == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= ol.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = ol.M(6.0f);
        }
        this.j = ld2.N1(this.h) + i2 + i4;
    }
}
