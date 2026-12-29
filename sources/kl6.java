// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kl6 extends o74 {
    public mdc A0;
    public final cl6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public TLRPC.MessageMedia z0;

    public kl6(Context context, PointF pointF, int i, TLRPC.MessageMedia messageMedia, mdc mdcVar, float f, int i2) {
        super(context, pointF);
        cl6 cl6Var = new cl6(context, f);
        this.v0 = cl6Var;
        cl6Var.setMaxWidth(i2);
        r(i, messageMedia, mdcVar);
        cl6Var.e(0, this.x0);
        addView(cl6Var, euh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    public static String q(double d) {
        double abs = Math.abs(d);
        double floor = Math.floor(abs);
        String k = mob.k(new StringBuilder(""), (int) floor, "°");
        double floor2 = Math.floor((abs - floor) * 60.0d);
        StringBuilder sb = new StringBuilder(k);
        sb.append(floor2 <= 0.0d ? "0" : "");
        sb.append(floor2 < 10.0d ? "0" : "");
        String k2 = mob.k(sb, (int) floor2, "'");
        double floor3 = Math.floor(Math.floor(floor2) * 60.0d);
        StringBuilder sb2 = new StringBuilder(k2);
        sb2.append(floor3 <= 0.0d ? "0" : "");
        sb2.append(floor3 < 10.0d ? "0" : "");
        return mob.k(sb2, (int) floor3, "\"");
    }

    @Override // o74
    public final n74 a() {
        return new jl6(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // o74
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // o74
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ag9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = y69.u(M, 2.0f, getPositionX(), scaleX);
        return new ag9(u, y69.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // o74
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override // o74
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // o74
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // o74
    public float getStickyPaddingTop() {
        return this.v0.N;
    }

    public int getType() {
        return this.y0;
    }

    public int getTypesCount() {
        return this.v0.getTypesCount() - (!this.w0 ? 1 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public final void r(int i, TLRPC.MessageMedia messageMedia, mdc mdcVar) {
        String str;
        this.z0 = messageMedia;
        this.A0 = mdcVar;
        String str2 = null;
        if (messageMedia instanceof TLRPC.TL_messageMediaGeo) {
            k3c k3cVar = messageMedia.geo;
            double d = k3cVar.lat;
            double d2 = k3cVar._long;
            StringBuilder sb = new StringBuilder(q(d));
            sb.append(d > 0.0d ? "N" : "S");
            sb.append(" ");
            sb.append(q(d2));
            sb.append(d2 > 0.0d ? "E" : "W");
            str = sb.toString();
        } else if (messageMedia instanceof TLRPC.TL_messageMediaVenue) {
            String upperCase = messageMedia.title.toUpperCase();
            str2 = ((TLRPC.TL_messageMediaVenue) messageMedia).emoji;
            str = upperCase;
        } else {
            str = "";
        }
        cl6 cl6Var = this.v0;
        cl6Var.d(i, str2);
        cl6Var.setText(str);
        m();
    }

    public void setColor(int i) {
        this.w0 = true;
        this.x0 = i;
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.y0 = i;
        this.v0.e(i, this.x0);
    }
}
