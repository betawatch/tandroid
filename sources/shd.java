// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class shd extends TLObject {
    public long bot_id;
    public boolean can_save_credentials;
    public String description;
    public long form_id;
    public lcc invoice;
    public d0c native_params;
    public String native_provider;
    public boolean password_missing;
    public z4d photo;
    public long provider_id;
    public skc saved_info;
    public String title;
    public String url;
    public ArrayList<rkc> additional_methods = new ArrayList<>();
    public ArrayList<tkc> saved_credentials = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();
}
