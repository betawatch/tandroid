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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hz6 extends sc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ iz6 r;

    public hz6(iz6 iz6Var) {
        this.r = iz6Var;
        Context context = iz6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = j0f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = j0f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = j0f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = j0f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        iz6 iz6Var = this.r;
        arrayList.add(new fz6(iz6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = iz6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new fz6((g07) obj));
        }
        f();
    }

    @Override // sc9
    public final int b() {
        return this.c.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((fz6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        fz6 fz6Var = (fz6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((ez6) pd9Var).v.setText(fz6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        gz6 gz6Var = (gz6) pd9Var;
        g07 g07Var = (g07) fz6Var.a;
        View view = gz6Var.v;
        view.setVisibility(0);
        gz6Var.x.setVisibility(4);
        view.setOnClickListener(new xe3(gz6Var, g07Var, b));
        gz6Var.y.setText(g07Var.d);
        ImageView imageView = gz6Var.w;
        hz6 hz6Var = gz6Var.z;
        Uri uri = g07Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(hz6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = g07Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? g07Var.e() ? hz6Var.n : hz6Var.e : hz6Var.h : hz6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new gz6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            knb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        ez6 ez6Var = new ez6(inflate);
        ez6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return ez6Var;
    }
}
