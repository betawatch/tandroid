// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u87 extends zo9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ v87 r;

    public u87(v87 v87Var) {
        this.r = v87Var;
        Context context = v87Var.n;
        this.d = LayoutInflater.from(context);
        this.e = aif.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = aif.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = aif.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = aif.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        v87 v87Var = this.r;
        arrayList.add(new s87(v87Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = v87Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new s87((t97) obj));
        }
        f();
    }

    @Override // zo9
    public final int b() {
        return this.c.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((s87) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        s87 s87Var = (s87) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((r87) vp9Var).v.setText(s87Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        t87 t87Var = (t87) vp9Var;
        t97 t97Var = (t97) s87Var.a;
        View view = t87Var.v;
        view.setVisibility(0);
        t87Var.x.setVisibility(4);
        view.setOnClickListener(new wi3(t87Var, t97Var, b));
        t87Var.y.setText(t97Var.d);
        ImageView imageView = t87Var.w;
        u87 u87Var = t87Var.z;
        Uri uri = t97Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(u87Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = t97Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? t97Var.e() ? u87Var.n : u87Var.e : u87Var.h : u87Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new t87(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            w5c.e();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        r87 r87Var = new r87(inflate);
        r87Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return r87Var;
    }
}
