// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class hqd extends TLObject {
    public long bot_id;
    public boolean can_save_credentials;
    public String description;
    public long form_id;
    public p8c invoice;
    public nub native_params;
    public String native_provider;
    public boolean password_missing;
    public ocd photo;
    public long provider_id;
    public zmc saved_info;
    public String title;
    public String url;
    public ArrayList<ymc> additional_methods = new ArrayList<>();
    public ArrayList<anc> saved_credentials = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();
}
