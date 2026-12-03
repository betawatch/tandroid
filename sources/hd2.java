// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hd2 {
    public final boolean a;
    public final ImageReceiver b;
    public final pc0 c;
    public final RectF d;
    public final u51 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public fg0 k;
    public int l;
    public we6 m;
    public boolean n;
    public final float[] o;

    public hd2(md2 md2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(md2Var);
        this.b = imageReceiver;
        this.c = new pc0((stb) null);
        this.d = new RectF();
        this.e = new u51(md2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(pl.M(16.0f) / 2);
        if (md2Var.O0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - pl.M(22.0f);
        this.j = pl.M(16.0f);
        StaticLayout X2 = md2.X2(M, md2.Nd, str);
        this.f = X2;
        if (X2 != null) {
            int M2 = pl.M(4.0f) + md2.N1(X2);
            M -= M2;
            this.j = ep9.v(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            pc0 pc0Var = this.c;
            pc0Var.o(tLObject);
            imageReceiver.U(tLObject, pc0Var, null);
            M -= pl.M(21.0f);
            this.j = ep9.v(21.0f, this.f == null ? pl.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder P3 = md2.P3(charSequence2);
        int i3 = i / 2;
        StaticLayout X22 = md2.X2(M - (P3 == null ? 0 : pl.M(4.0f) + Math.min(i3, (int) Math.ceil(md2.Od.measureText(P3, 0, P3.length())))), textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int M3 = pl.M(4.0f) + md2.N1(X22);
            M -= M3;
            this.j = ((this.f != null || this.i) ? 0 : pl.M(6.0f)) + M3 + this.j;
        }
        StaticLayout X23 = M > pl.M(24.0f) ? md2.X2(Math.min(i3, M), md2.Od, P3) : null;
        this.h = X23;
        if (X23 == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= pl.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = pl.M(6.0f);
        }
        this.j = md2.N1(this.h) + i2 + i4;
    }
}
