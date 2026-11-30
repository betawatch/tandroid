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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qx6 extends xa9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ rx6 r;

    public qx6(rx6 rx6Var) {
        this.r = rx6Var;
        Context context = rx6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = hye.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = hye.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = hye.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = hye.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        rx6 rx6Var = this.r;
        arrayList.add(new ox6(rx6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = rx6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new ox6((oy6) obj));
        }
        f();
    }

    @Override // xa9
    public final int b() {
        return this.c.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((ox6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        ox6 ox6Var = (ox6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((nx6) ub9Var).v.setText(ox6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        px6 px6Var = (px6) ub9Var;
        oy6 oy6Var = (oy6) ox6Var.a;
        View view = px6Var.v;
        view.setVisibility(0);
        px6Var.x.setVisibility(4);
        view.setOnClickListener(new kd3(px6Var, oy6Var, b));
        px6Var.y.setText(oy6Var.d);
        ImageView imageView = px6Var.w;
        qx6 qx6Var = px6Var.z;
        Uri uri = oy6Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(qx6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = oy6Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? oy6Var.e() ? qx6Var.n : qx6Var.e : qx6Var.h : qx6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new px6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            llb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        nx6 nx6Var = new nx6(inflate);
        nx6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return nx6Var;
    }
}
