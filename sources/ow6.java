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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ow6 extends r99 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ pw6 r;

    public ow6(pw6 pw6Var) {
        this.r = pw6Var;
        Context context = pw6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = kwe.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = kwe.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = kwe.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = kwe.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        pw6 pw6Var = this.r;
        arrayList.add(new mw6(pw6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = pw6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new mw6((nx6) obj));
        }
        f();
    }

    @Override // r99
    public final int b() {
        return this.c.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((mw6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        mw6 mw6Var = (mw6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((lw6) na9Var).v.setText(mw6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        nw6 nw6Var = (nw6) na9Var;
        nx6 nx6Var = (nx6) mw6Var.a;
        View view = nw6Var.v;
        view.setVisibility(0);
        nw6Var.x.setVisibility(4);
        view.setOnClickListener(new hd3(nw6Var, nx6Var, b));
        nw6Var.y.setText(nx6Var.d);
        ImageView imageView = nw6Var.w;
        ow6 ow6Var = nw6Var.z;
        Uri uri = nx6Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(ow6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = nx6Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? nx6Var.e() ? ow6Var.n : ow6Var.e : ow6Var.h : ow6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new nw6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            wtb.g();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        lw6 lw6Var = new lw6(inflate);
        lw6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return lw6Var;
    }
}
