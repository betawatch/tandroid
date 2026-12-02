// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class ga1 implements e06, Serializable {
    public static final Object NO_RECEIVER = fa1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient e06 reflected;
    private final String signature;

    public ga1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // e06
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // e06
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public e06 compute() {
        e06 e06Var = this.reflected;
        if (e06Var != null) {
            return e06Var;
        }
        e06 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public e06 computeReflected() {
        md9.a.getClass();
        return this;
    }

    @Override // d06
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public f06 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return md9.a(cls);
        }
        md9.a.getClass();
        return new xy7(cls);
    }

    @Override // e06
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract e06 getReflected();

    @Override // e06
    public j06 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // e06
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // e06
    public k06 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // e06
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // e06
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // e06
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
